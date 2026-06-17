package com.example.grademanagement.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.grademanagement.common.Result;
import com.example.grademanagement.entity.Score;
import com.example.grademanagement.service.ScoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/score")
public class ScoreController {

    @Autowired
    private ScoreService scoreService;

    // 分页查询成绩
    @GetMapping("/page")
    public Result<Page<Score>> page(@RequestParam(defaultValue = "1") Integer current,
                                    @RequestParam(defaultValue = "10") Integer size,
                                    @RequestParam(required = false) Long studentId,
                                    @RequestParam(required = false) Long courseId) {
        LambdaQueryWrapper<Score> wrapper = new LambdaQueryWrapper<>();
        if (studentId != null) {
            wrapper.eq(Score::getStudentId, studentId);
        }
        if (courseId != null) {
            wrapper.eq(Score::getCourseId, courseId);
        }
        wrapper.orderByDesc(Score::getUpdateTime);
        return Result.success(scoreService.page(new Page<>(current, size), wrapper));
    }

    // 新增成绩
    @PostMapping("/add")
    public Result<Void> add(@RequestBody Score score) {
        scoreService.save(score);
        return Result.success();
    }

    // 修改成绩
    @PutMapping("/update")
    public Result<Void> update(@RequestBody Score score) {
        scoreService.updateById(score);
        return Result.success();
    }

    // 删除成绩
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        scoreService.removeById(id);
        return Result.success();
    }
}