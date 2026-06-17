package com.example.grademanagement.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.grademanagement.entity.Course;
import com.example.grademanagement.mapper.CourseMapper;
import com.example.grademanagement.service.CourseService;
import org.springframework.stereotype.Service;

@Service
public class CourseServiceImpl extends ServiceImpl<CourseMapper, Course> implements CourseService {
}