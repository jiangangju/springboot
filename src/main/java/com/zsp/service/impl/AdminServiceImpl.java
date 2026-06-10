package com.zsp.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zsp.mapper.AdminMapper;
import com.zsp.model.entity.Admin;
import com.zsp.service.AdminService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@Slf4j
public class AdminServiceImpl extends ServiceImpl<AdminMapper, Admin> implements AdminService {
}
