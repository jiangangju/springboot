package com.zsp.converter;

import com.zsp.myenum.GenderEnum;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToGenderEnumConverter implements Converter<String, GenderEnum> {

 @Override
 public GenderEnum convert(String source) {
  if (source == null) {
   return null;
  }
  // 支持字符串/大小写兼容
  return GenderEnum.valueOf(source.toUpperCase());
 }
}