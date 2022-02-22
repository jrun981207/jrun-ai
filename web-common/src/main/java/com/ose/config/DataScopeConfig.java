package com.ose.config;
import cn.dev33.satoken.stp.StpUtil;
import mybatis.mate.datascope.AbstractDataScopeProvider;
import mybatis.mate.datascope.DataColumnProperty;
import mybatis.mate.datascope.DataScopeProperty;
import mybatis.mate.datascope.IDataScopeProvider;
import net.sf.jsqlparser.expression.Parenthesis;
import net.sf.jsqlparser.expression.StringValue;
import net.sf.jsqlparser.expression.operators.conditional.AndExpression;
import net.sf.jsqlparser.expression.operators.relational.*;
import net.sf.jsqlparser.schema.Column;
import net.sf.jsqlparser.statement.select.PlainSelect;
import org.apache.ibatis.mapping.MappedStatement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

/**
 * 数据范围配置中心
 */
@Configuration
public class DataScopeConfig {
    public final static String SYS_DICTIONARY = "system_dictionary";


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

            @Override
            public void processInsert(Object[] args, MappedStatement mappedStatement, DataScopeProperty dataScopeProperty) {
                System.err.println("------------------  执行【插入】你可以干点什么");
            }

            @Override
            public void processDelete(Object[] args, MappedStatement mappedStatement, DataScopeProperty dataScopeProperty) {
                System.err.println("------------------  执行【删除】 你可以干点什么");
            }

            @Override
            public void processUpdate(Object[] args, MappedStatement mappedStatement, DataScopeProperty dataScopeProperty) {
                System.err.println("------------------  执行【更新】 你可以干点什么");
            }
        };
    }
}
