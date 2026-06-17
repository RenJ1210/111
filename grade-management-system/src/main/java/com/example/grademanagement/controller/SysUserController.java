package com.example.grademanagement.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.grademanagement.common.Result;
import com.example.grademanagement.entity.SysUser;
import com.example.grademanagement.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class SysUserController {
    @Autowired
    private SysUserService sysUserService;

    /**
     * 用户登录接口
     * 请求地址：POST http://localhost:8080/api/user/login
     */
    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody SysUser user) {
        SysUser loginUser = sysUserService.login(user.getUsername(), user.getPassword());
        if (loginUser == null) {
            return Result.fail("账号或密码错误");
        }

        // 封装返回数据，不返回密码给前端
        Map<String, Object> data = new HashMap<>();
        data.put("id", loginUser.getId());
        data.put("username", loginUser.getUsername());
        data.put("name", loginUser.getName());
        data.put("role", loginUser.getRole());

        return Result.success(data);
    }
    // 分页查询用户列表
    @GetMapping("/page")
    public Result<Page<SysUser>> page(@RequestParam(defaultValue = "1") Integer current,
                                      @RequestParam(defaultValue = "10") Integer size,
                                      @RequestParam(required = false) String name,
                                      @RequestParam(required = false) String role) {
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        if (name != null && !name.isEmpty()) {
            wrapper.like(SysUser::getName, name);
        }
        if (role != null && !role.isEmpty()) {
            wrapper.eq(SysUser::getRole, role);
        }
        wrapper.orderByDesc(SysUser::getCreateTime);
        return Result.success(sysUserService.page(new Page<>(current, size), wrapper));
    }

    // 新增用户
    @PostMapping
    public Result<Void> add(@RequestBody SysUser user) {
        // 默认密码123456
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            user.setPassword("123456");
        }
        sysUserService.save(user);
        return Result.success();
    }

    // 修改用户
    @PutMapping
    public Result<Void> update(@RequestBody SysUser user) {
        sysUserService.updateById(user);
        return Result.success();
    }

    // 删除用户
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        sysUserService.removeById(id);
        return Result.success();
    }

    // 根据角色获取用户列表（教师下拉框用）
    @GetMapping("/list/{role}")
    public Result<List<SysUser>> getListByRole(@PathVariable String role) {
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getRole, role);
        return Result.success(sysUserService.list(wrapper));
    }

}