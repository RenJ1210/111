package com.example.grademanagement.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.grademanagement.entity.TeacherCourse;
import com.example.grademanagement.mapper.TeacherCourseMapper;
import com.example.grademanagement.service.TeacherCourseService;
import org.springframework.stereotype.Service;

@Service
public class TeacherCourseServiceImpl extends ServiceImpl<TeacherCourseMapper, TeacherCourse> implements TeacherCourseService {
}