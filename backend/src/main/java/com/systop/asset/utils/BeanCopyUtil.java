package com.systop.asset.utils;


import org.springframework.beans.BeanUtils;

import java.util.List;
import java.util.stream.Collectors;

public class BeanCopyUtil {

    public static <T> T classVo(Object o, Class<T> cla){
        T result = null;
        try {
            result = cla.newInstance();
            BeanUtils.copyProperties(o,result);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    public static <O,T> List<T> classListVo(List<O> list, Class<T> cla){
        return list.stream()
                .map(o -> classVo(o, cla))
                .collect(Collectors.toList());
    }
}
