package com.run.config;
import cn.dev33.satoken.stp.StpUtil;
import com.run.module.sys.entity.SysUser;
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


    @Bean
    public IDataScopeProvider dataScopeProvider() {
        return new AbstractDataScopeProvider() {

            /**
             * 这里是 Select 查询 Where 条件
             */
            @Override
            public void setWhere(PlainSelect plainSelect, Object[] args, DataScopeProperty dataScopeProperty) {

            }

            @SneakyThrows
            @Override
            public void processInsert(Object[] args, MappedStatement mappedStatement, DataScopeProperty dataScopeProperty)  {

            }

            @Override
            public void processDelete(Object[] args, MappedStatement mappedStatement, DataScopeProperty dataScopeProperty) {

            }

            @SneakyThrows
            @Override
            public void processUpdate(Object[] args, MappedStatement mappedStatement, DataScopeProperty dataScopeProperty) {

            }
        };
    }
}
