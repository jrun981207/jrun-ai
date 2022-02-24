package com.ose.module.config;
import cn.dev33.satoken.stp.StpUtil;
import com.alibaba.fastjson.JSONObject;
import com.ose.config.CustomIdGenerator;
import com.ose.module.sys.entity.SystemUser;
import lombok.SneakyThrows;
import mybatis.mate.datascope.AbstractDataScopeProvider;
import mybatis.mate.datascope.DataScopeProperty;
import mybatis.mate.datascope.IDataScopeProvider;
import net.sf.jsqlparser.statement.select.PlainSelect;
import org.apache.ibatis.binding.MapperMethod;
import org.apache.ibatis.mapping.MappedStatement;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.lang.reflect.Field;
import java.util.Date;

/**
 * 数据权限配置中心
 */
@Configuration
public class DataScopeConfig {
    public final static String SYS_DICTIONARY = "system_dictionary";
    public final static String SYS_MENU = "sys_menu";


    @Bean
    public IDataScopeProvider dataScopeProvider() {
        return new AbstractDataScopeProvider() {

            /**
             * 这里是 Select 查询 Where 条件
             */
            @Override
            public void setWhere(PlainSelect plainSelect, Object[] args, DataScopeProperty dataScopeProperty) {
                System.err.println("------------------  执行【查询】 你可以干点什么");
            }

            @SneakyThrows
            @Override
            public void processInsert(Object[] args, MappedStatement mappedStatement, DataScopeProperty dataScopeProperty)  {
                Object arg = args[1];
                if (arg != null) {
                    Class clazz=arg.getClass();
                    Date date = new Date();
                    //从缓存中获取用户信息
                    SystemUser user = (SystemUser) StpUtil.getSession().get("user");
                    //主键ID
                    Field id=clazz.getDeclaredField("id");
                    id.setAccessible(true);
                    id.set(arg,new CustomIdGenerator().nextUUID(null));
                    //创建人信息
                    Field createId=clazz.getDeclaredField("createId");
                    createId.setAccessible(true);
                    createId.set(arg,user.getId());
                    Field createBy=clazz.getDeclaredField("createBy");
                    createBy.setAccessible(true);
                    createBy.set(arg,user.getUserName());
                    Field createDate=clazz.getDeclaredField("createDate");
                    createDate.setAccessible(true);
                    createDate.set(arg,date);
                    //修改人信息
                    Field updateId=clazz.getDeclaredField("updateId");
                    updateId.setAccessible(true);
                    updateId.set(arg,user.getId());
                    Field updateBy=clazz.getDeclaredField("updateBy");
                    updateBy.setAccessible(true);
                    updateBy.set(arg,user.getUserName());
                    Field updateDate=clazz.getDeclaredField("updateDate");
                    updateDate.setAccessible(true);
                    updateDate.set(arg,date);
                }
                System.err.println("------------------  执行【插入】你可以干点什么");
            }

            @Override
            public void processDelete(Object[] args, MappedStatement mappedStatement, DataScopeProperty dataScopeProperty) {
                System.err.println("------------------  执行【删除】 你可以干点什么");
            }

            @SneakyThrows
            @Override
            public void processUpdate(Object[] args, MappedStatement mappedStatement, DataScopeProperty dataScopeProperty) {
                Object argOne = args[1];
                Object arg = ((MapperMethod.ParamMap) argOne).get("et");
                if (arg != null) {
                    Class clazz=arg.getClass();
                    Date date = new Date();
                    //从缓存中获取用户信息
                    SystemUser user = (SystemUser) StpUtil.getSession().get("user");
                    //修改人信息
                    Field updateId=clazz.getDeclaredField("updateId");
                    updateId.setAccessible(true);
                    updateId.set(arg,user.getId());
                    Field updateBy=clazz.getDeclaredField("updateBy");
                    updateBy.setAccessible(true);
                    updateBy.set(arg,user.getUserName());
                    Field updateDate=clazz.getDeclaredField("updateDate");
                    updateDate.setAccessible(true);
                    updateDate.set(arg,date);
                }
                System.err.println("------------------  执行【更新】 你可以干点什么");
            }
        };
    }
}
