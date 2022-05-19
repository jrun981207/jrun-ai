package com.run.config;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.autoconfigure.ConfigurationCustomizer;
import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.baomidou.mybatisplus.extension.MybatisMapWrapperFactory;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.handler.TenantLineHandler;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.TenantLineInnerInterceptor;
import com.run.module.sys.entity.SysUser;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.LongValue;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * 数据层config配置
 *
 * @author jiangrun
 * @since 2022-03-10
 */
@Configuration
public class MyBatisConfig implements MetaObjectHandler {

    /**
     * 返回map 下划线转驼峰配置
     * @return
     */
    @Bean
    public ConfigurationCustomizer configurationCustomizer() {
        return i -> i.setObjectWrapperFactory(new MybatisMapWrapperFactory());
    }

    /**
     * 新多租户插件配置 - 分页插件配置
     * @return
     */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        //新多租户插件配置,租房插件必须要在分页插件前
        interceptor.addInnerInterceptor(new TenantLineInnerInterceptor(new TenantLineHandler() {
            @Override
            public Expression getTenantId() {
                return new LongValue(1);
            }
            // 这是 default 方法,默认返回 false 表示所有表都需要拼多租户条件
            @Override
            public boolean ignoreTable(String tableName) {
                return !"sys_user".equalsIgnoreCase(tableName);
            }
        }));
        //分页插件配置
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
        return interceptor;
    }

    /**
     * 自动填充功能-插入
     * @param metaObject
     */
    @Override
    public void insertFill(MetaObject metaObject) {
        SysUser user = (SysUser) StpUtil.getSession().get("user");
        Date date = new Date();
        //创建人ID
        this.strictInsertFill(metaObject,"createId",Long.class,user.getId());
        //创建人
        this.strictInsertFill(metaObject, "createBy", String.class, user.getUserName());
        //创建时间
        this.strictInsertFill(metaObject, "createDate", Date.class, date);
        //更新人ID
        this.strictInsertFill(metaObject, "updateId",Long.class,user.getId());
        //更新人
        this.strictInsertFill(metaObject, "updateBy", String.class, user.getUserName());
        //更新时间
        this.strictInsertFill(metaObject, "updateDate", Date.class, date);
    }

    /**
     * 自动填充功能-更新
     * @param metaObject
     */
    @Override
    public void updateFill(MetaObject metaObject) {
        SysUser user = (SysUser) StpUtil.getSession().get("user");
        //更新人ID
        this.strictInsertFill(metaObject, "updateId",Long.class,user.getId());
        //更新人
        this.strictInsertFill(metaObject, "updateBy", String.class, user.getUserName());
        //更新时间
        this.strictInsertFill(metaObject, "updateDate", Date.class, new Date());
    }
}
