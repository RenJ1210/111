package com.example.grademanagement.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.grademanagement.common.Result;
import com.example.grademanagement.entity.Major;
import com.example.grademanagement.service.MajorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/major")
public class MajorController {

    @Autowired
    private MajorService majorService;

    // 分页查询专业列表
    @GetMapping("/page")
    public Result<Page<Major>> page(@RequestParam(defaultValue = "1") Integer current,
                                    @RequestParam(defaultValue = "10") Integer size,
                                    @RequestParam(required = false) String majorName) {
        LambdaQueryWrapper<Major> wrapper = new LambdaQueryWrapper<>();
        if (majorName != null && !majorName.isEmpty()) {
            wrapper.like(Major::getMajorName, majorName);
        }
        wrapper.orderByDesc(Major::getCreateTime);
        return Result.success(majorService.page(new Page<>(current, size), wrapper));
    }

    // 新增专业
    @PostMapping
    public Result<Void> add(@RequestBody Major major) {
        majorService.save(major);
        return Result.success();
    }

    // 修改专业
    @PutMapping
    public Result<Void> update(@RequestBody Major major) {
        majorService.updateById(major);
        return Result.success();
    }

    // 删除专业
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        majorService.removeById(id);
        return Result.success();
    }

    // 获取全部专业列表（前端下拉框用）
    @GetMapping("/list")
    public Result<List<Major>> list() {
        return Result.success(majorService.list());
    }
}