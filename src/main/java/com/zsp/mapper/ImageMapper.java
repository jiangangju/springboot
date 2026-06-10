package com.zsp.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zsp.model.entity.MyImage;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ImageMapper extends BaseMapper<MyImage> {
}
