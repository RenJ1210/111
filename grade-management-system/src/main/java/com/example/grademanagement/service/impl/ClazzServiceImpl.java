package com.example.grademanagement.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.grademanagement.entity.Clazz;
import com.example.grademanagement.mapper.ClazzMapper;
import com.example.grademanagement.service.ClazzService;
import org.springframework.stereotype.Service;

@Service
public class ClazzServiceImpl extends ServiceImpl<ClazzMapper, Clazz> implements ClazzService {
}