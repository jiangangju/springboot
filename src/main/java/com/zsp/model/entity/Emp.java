package com.zsp.model.entity;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
@Schema(description = "员工信息实体类")
@TableName("t_emp")
public class Emp implements Serializable {
    @Schema(description = "序号，自动增长列",name = "员工序号")
    @TableId(value = "emp_id",type = IdType.AUTO)// 默认主键列是id
    private Integer empId;
    @Schema(description = "编号长度一致，都是10位，编号唯一",name = "员工编号")
    private String empNo;
    private String empName;
    private Integer empDeptId;
    //@TableField("emp_sex")
    private String empSex;
    private String empEducation;
    private String empEmail;
    private String empPhone;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date empEntryTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss") //格式化json的日期输出方式，日期字符串
    @JSONField(format = "yyyy-MM-dd HH:mm:ss") // json字符串转换为日期
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") //字符串转日期类型
    @TableField(fill = FieldFill.INSERT)
    private Date empCreateTime;


    @TableField(exist = false)//忽略这一项
    private Dept dept;//表中没有这一列

}
