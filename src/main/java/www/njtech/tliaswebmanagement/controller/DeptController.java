package www.njtech.tliaswebmanagement.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import www.njtech.tliaswebmanagement.anno.Log;
import www.njtech.tliaswebmanagement.pojo.Dept;
import www.njtech.tliaswebmanagement.pojo.DeptQuery;
import www.njtech.tliaswebmanagement.pojo.PageResult;
import www.njtech.tliaswebmanagement.pojo.Result;
import www.njtech.tliaswebmanagement.service.DeptService;

import java.util.List;
@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {
    @Autowired
    private DeptService deptService;
    @GetMapping
    public Result list() {
        log.info("查询部门列表");
    List<Dept> deptList = deptService.findall();
    return Result.success(deptList);

    }
    @GetMapping("/page")
    public Result page(DeptQuery query) {
        log.info("分页查询部门列表");
        PageResult<Dept> pageResult = deptService.findPage(query);
        return Result.success(pageResult);
    }


    @DeleteMapping
    public Result Delete(@RequestParam("id") Integer id) {
        log.info("删除部门:{}", id);
        deptService.delete(id);
        return Result.success();
    }

    @PostMapping
    public Result add(@RequestBody Dept dept) {
        log.info("添加部门:{}", dept);
        deptService.add(dept);
        return Result.success();
    }
    @GetMapping("/{id}")
    public Result get(@PathVariable

                          Integer id) {

    Dept dept = deptService.getById(id);
    return Result.success(dept);
    }

    @PutMapping
    @Log
    public Result update(@RequestBody Dept dept) {
        log.info("更新部门:{}", dept);
        deptService.update(dept);
        return Result.success();
    }
}
