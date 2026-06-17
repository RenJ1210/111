package com.example.grademanagement.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.grademanagement.common.Result;
import com.example.grademanagement.entity.Course;
import com.example.grademanagement.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/course")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping("/page")
    public Result<Page<Course>> page(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String courseName
    ){
        LambdaQueryWrapper<Course> wrapper = new LambdaQueryWrapper<>();
        if (courseName != null && !courseName.isEmpty()) {
            wrapper.like(Course::getCourseName, courseName);
        }
        wrapper.orderByDesc(Course::getCreateTime);
        return Result.success(courseService.page(new Page<>(current, size), wrapper));
    }

    @PostMapping("/add")
    public Result<Void> add(@RequestBody Course course){
        courseService.save(course);
        return Result.success();
    }

    @PutMapping("/update")
    public Result<Void> update(@RequestBody Course course){
        courseService.updateById(course);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> del(@PathVariable Long id){
        courseService.removeById(id);
        return Result.success();
    }

    @GetMapping("/all")
    public Result<List<Course>> getAllCourse(){
        return Result.success(courseService.list());
    }
}