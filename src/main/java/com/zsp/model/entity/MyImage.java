package com.zsp.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
@TableName("t_img")
public class MyImage implements Serializable {
    @TableId(value = "img_id",type = IdType.AUTO)
    private Integer imgId;   // 序号
    private String imgName;  // 图片名字
    private String imgPath;     // 图片在数据库里保存的路径
    private String imgUrl;   // 链接到的对应的网址
}
