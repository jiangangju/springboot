package com.zsp.converter;

import com.zsp.model.vo.UserVo;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

/**
 * String 转 User 转换器
 * S: 源类型 String
 * T: 目标类型 User
 */
@Component // 交给 Spring 管理，自动生效
public class StringToUserConverter implements Converter<String, UserVo> {

    @Override
    public UserVo convert(String source) {
        if (source == null || source.isEmpty()) {
            return null;
        }

        // 按逗号分割字符串
        String[] arr = source.split(",");
        if (arr.length != 2) {
            throw new IllegalArgumentException("用户格式错误，正确格式：name,age");
        }

        UserVo user = new UserVo();
        user.setName(arr[0]);
        user.setAge(Integer.parseInt(arr[1]));
        return user;
    }
}