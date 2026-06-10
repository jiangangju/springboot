package com.zsp.model.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
@TableName("t_user")
public class Admin implements Serializable {
    private Integer userId;
    private String userLoginName;
    private String userPass;
    private String userName;
    private Date userBirth;
    private Integer userStatus;

}
