package com.zsp.myenum;

public enum GenderEnum {
 MALE("男"),
 FEMALE("女");

 private final String desc;

 GenderEnum(String desc) {
  this.desc = desc;
 }
}