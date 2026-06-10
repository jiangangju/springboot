package com.zsp.util;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

//统一前后端的数据结构，方便前端的统一调用
@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class MyResponse3<T> implements Serializable {
    //https://www.cnblogs.com/lxinxuan/archive/2009/10/22/1588053.html
    private Integer statusCode=200;//响应码（状态码），响应是否成功
    private Boolean success=false;//操作是否成功
    private String msg;//操作之后的返回消息
    private T obj;//返回的数据(由于前端写死了，只能用data了)

}
