package com.example.grademanagement.controller;
import com.example.grademanagement.common.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/teacher")
public class TeacherController {
    @GetMapping("/all")
    public Result<List<?>> getAllTeacher(){
        return Result.success(null);
    }
}