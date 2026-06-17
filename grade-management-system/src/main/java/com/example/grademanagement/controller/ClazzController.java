package com.example.grademanagement.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.grademanagement.common.Result;
import com.example.grademanagement.entity.Clazz;
import com.example.grademanagement.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/clazz")
public class ClazzController {

    @Autowired
    private ClazzService clazzService;

    // 分页查询班级
    @GetMapping("/page")
    public Result<Page<Clazz>> page(@RequestParam(defaultValue = "1") Integer current,
                                    @RequestParam(defaultValue = "10") Integer size,
                                    @RequestParam(required = false) Long majorId) {
        LambdaQueryWrapper<Clazz> wrapper = new LambdaQueryWrapper<>();
        if (majorId != null) {
            wrapper.eq(Clazz::getMajorId, majorId);
        }
        wrapper.orderByDesc(Clazz::getCreateTime);
        return Result.success(clazzService.page(new Page<>(current, size), wrapper));
    }

    // 新增班级
    @PostMapping
    public Result<Void> add(@RequestBody Clazz clazz) {
        clazzService.save(clazz);
        return Result.success();
    }

    // 修改班级
    @PutMapping
    public Result<Void> update(@RequestBody Clazz clazz) {
        clazzService.updateById(clazz);
        return Result.success();
    }

    // 删除班级
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        clazzService.removeById(id);
        return Result.success();
    }

    // 根据专业ID获取班级列表
    @GetMapping("/list/{majorId}")
    public Result<List<Clazz>> getByMajorId(@PathVariable Long majorId) {
        LambdaQueryWrapper<Clazz> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Clazz::getMajorId, majorId);
        return Result.success(clazzService.list(wrapper));
    }

    @GetMapping("/all")
    public Result<List<Clazz>> getAllClazz() {
        List<Clazz> list = clazzService.list();
        return Result.success(list);
    }
}