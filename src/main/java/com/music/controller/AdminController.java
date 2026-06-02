package com.music.controller;

import com.music.entity.Admin;
import com.music.result.Result;
import com.music.service.AdminService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/*
管理员
 */
@RestController
@RequestMapping("/admin")
public class AdminController {
    @Resource
    private AdminService adminService;

    /**
      查询所有
     */
    @RequestMapping(value = "/list",method = RequestMethod.GET)
    public Result listAll() {
        List<Admin> list = adminService.list();
        return Result.success(list);
    }

    /**
    * 新增
    */
    @RequestMapping("/add")
    public Result add(Admin admin){
        adminService.save(admin);
        return Result.success(admin);
    }

    /**
     * 修改
     */
    @RequestMapping("/updateById/{id}")
    public Result update(Admin admin){
        adminService.updateById(admin);
        return Result.success(admin);
    }
    /**
     * 单个删除
     */
    @RequestMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        adminService.removeById(id);
        return Result.success();
    }
    /**
     * 单个查询
     */
    @RequestMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        Admin admin = adminService.getById(id);
        return Result.success(admin);
    }


}
