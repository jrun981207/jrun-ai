package com.run.config;

import cn.dev33.satoken.stp.StpUtil;

import com.run.module.enums.common.WhetherEnum;
import com.run.module.sys.entity.SysUser;
import lombok.SneakyThrows;
import mybatis.mate.datascope.AbstractDataScopeProvider;
import mybatis.mate.datascope.DataColumnProperty;
import mybatis.mate.datascope.DataScopeProperty;
import mybatis.mate.datascope.IDataScopeProvider;
import net.sf.jsqlparser.expression.Parenthesis;
import net.sf.jsqlparser.expression.StringValue;
import net.sf.jsqlparser.expression.operators.conditional.AndExpression;
import net.sf.jsqlparser.expression.operators.relational.ExpressionList;
import net.sf.jsqlparser.expression.operators.relational.InExpression;
import net.sf.jsqlparser.expression.operators.relational.ItemsList;
import net.sf.jsqlparser.expression.operators.relational.LikeExpression;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import net.sf.jsqlparser.schema.Column;
import net.sf.jsqlparser.statement.select.PlainSelect;
import org.apache.ibatis.mapping.MappedStatement;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * 数据权限配置中心
 */
@Configuration
public class DataScopeConfig {
    public final static String SALE_ORDER = "SALE_ORDER";
    public final static String TEST_CLASS = "testClass";

    @Bean
    public IDataScopeProvider dataScopeProvider() {
        return new AbstractDataScopeProvider() {

            /**
             * 这里是 Select 查询 Where 条件
             */
            @SneakyThrows
            @Override
            public void setWhere(PlainSelect plainSelect, Object[] args, DataScopeProperty dataScopeProperty) {
                System.out.println(String.format("我来了[%s]", new Date().toString()));
                //销售订单
                if (SALE_ORDER.equals(dataScopeProperty.getType())) {
                    SysUser user = (SysUser) StpUtil.getSession().get("user");
                    //不为管理员角色
                    if (WhetherEnum.NO.getCode().equals(user.getAdmin())) {
                        List<DataColumnProperty> dataColumns = dataScopeProperty.getColumns();
                        dataColumns.forEach((dataColumn) -> {
                            if ("create_id".equals(dataColumn.getName())) {
                                ItemsList itemsList = new ExpressionList(Arrays.asList(
                                        //当前用户ID
                                        new StringValue(StpUtil.getLoginId().toString())
                                ));
                                InExpression inExpression = new InExpression(new Column(dataColumn.getAliasDotName()), itemsList);
                                if (null == plainSelect.getWhere()) {
                                    // 不存在 where 条件
                                    plainSelect.setWhere(new Parenthesis(inExpression));
                                } else {
                                    // 存在 where 条件 and 处理
                                    plainSelect.setWhere(new AndExpression(plainSelect.getWhere(), inExpression));
                                }
                            }
                        });
                    }
                }
                /*// SQL解析写法
                Expression selectExpression = CCJSqlParserUtil.parseCondExpression(" 1= 1 ", true);
                plainSelect.setWhere(new AndExpression(plainSelect.getWhere(), selectExpression));*/
            }

            @SneakyThrows
            @Override
            public void processInsert(Object[] args, MappedStatement mappedStatement, DataScopeProperty dataScopeProperty) {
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
