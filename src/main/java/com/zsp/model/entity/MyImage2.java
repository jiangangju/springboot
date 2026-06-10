package com.zsp.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors
public class MyImage2 implements Serializable {
    private String id; // id
    private String imgUrl; //图片地址
}
