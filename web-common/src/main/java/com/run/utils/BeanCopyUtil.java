package com.run.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.serializer.SimplePropertyPreFilter;
import com.google.common.collect.Lists;
import com.run.exception.RunException;
import org.springframework.util.CollectionUtils;

import java.util.List;

public class BeanCopyUtil {

    public BeanCopyUtil() {
    }

    /**
     * 对象复制
     *
     * @param source
     * @param targetClass
     * @param ignoreFields
     * @param <T>
     * @return
     */
    public static <T> T properties(Object source, Class<T> targetClass, String... ignoreFields) {
        if (source == null) {
            return null;
        } else if (targetClass == null) {
            throw new RunException("复制失败，目标对象不能为空");
        } else {
            SimplePropertyPreFilter fastJsonFilter = null;
            if (ignoreFields != null) {
                fastJsonFilter = new SimplePropertyPreFilter(targetClass, new String[0]);
                fastJsonFilter.getExcludes().addAll(Lists.newArrayList(ignoreFields));
            }

            String sourceJson = JSON.toJSONString(source, fastJsonFilter, new SerializerFeature[]{SerializerFeature.IgnoreNonFieldGetter});
            if (sourceJson.startsWith("[")) {
                throw new RunException("集合请用propertiesList进行复制");
            } else {
                T targetObject = JSON.parseObject(sourceJson, targetClass);
                return targetObject;
            }
        }
    }

    /**
     * 集合复制
     *
     * @param sourceList
     * @param targetClass
     * @param ignoreFields
     * @param <T>
     * @return
     */
    public static <T> List<T> propertiesList(List<?> sourceList, Class<T> targetClass, String... ignoreFields) {
        if (CollectionUtils.isEmpty(sourceList)) {
            return null;
        } else if (targetClass == null) {
            throw new RunException("复制失败，目标对象不能为空");
        } else {
            SimplePropertyPreFilter fastJsonFilter = null;
            if (ignoreFields != null) {
                fastJsonFilter = new SimplePropertyPreFilter(targetClass, new String[0]);
                fastJsonFilter.getExcludes().addAll(Lists.newArrayList(ignoreFields));
            }

            String sourceJson = JSON.toJSONString(sourceList, fastJsonFilter, new SerializerFeature[]{SerializerFeature.IgnoreNonFieldGetter});
            List<T> parseArray = JSON.parseArray(sourceJson, targetClass);
            return parseArray;
        }
    }
}

