package com.run.config;
import lombok.SneakyThrows;
import mybatis.mate.datascope.AbstractDataScopeProvider;
import mybatis.mate.datascope.DataScopeProperty;
import mybatis.mate.datascope.IDataScopeProvider;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.operators.conditional.AndExpression;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import net.sf.jsqlparser.statement.select.PlainSelect;
import org.apache.ibatis.mapping.MappedStatement;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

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
            @SneakyThrows
            @Override
            public void setWhere(PlainSelect plainSelect, Object[] args, DataScopeProperty dataScopeProperty) {
                System.err.println("------------------  执行【查询】 你可以干点什么");
                Expression selectExpression = CCJSqlParserUtil.parseCondExpression(" 1= 1 ", true);
                plainSelect.setWhere(new AndExpression(plainSelect.getWhere(), selectExpression));
                System.err.println("------------------  执行【查询】 你可以干点什么");
            }

            @SneakyThrows
            @Override
            public void processInsert(Object[] args, MappedStatement mappedStatement, DataScopeProperty dataScopeProperty)  {
                System.err.println("------------------  执行【插入】 你可以干点什么");
            }

            @Override
            public void processDelete(Object[] args, MappedStatement mappedStatement, DataScopeProperty dataScopeProperty) {
                System.err.println("------------------  执行【删除】 你可以干点什么");

            }

            @SneakyThrows
            @Override
            public void processUpdate(Object[] args, MappedStatement mappedStatement, DataScopeProperty dataScopeProperty) {
                System.err.println("------------------  执行【更新】 你可以干点什么");
            }
        };
    }
}
