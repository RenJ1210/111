package com.example.grademanagement.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.grademanagement.entity.Major;
import com.example.grademanagement.mapper.MajorMapper;
import com.example.grademanagement.service.MajorService;
import org.springframework.stereotype.Service;

@Service
public class MajorServiceImpl extends ServiceImpl<MajorMapper, Major> implements MajorService {
}