package www.njtech.tliaswebmanagement.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import www.njtech.tliaswebmanagement.anno.Log;
import www.njtech.tliaswebmanagement.pojo.Emp;
import www.njtech.tliaswebmanagement.pojo.EmpQueryParam;
import www.njtech.tliaswebmanagement.pojo.PageResult;
import www.njtech.tliaswebmanagement.pojo.Result;
import www.njtech.tliaswebmanagement.service.EmpService;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {

    @Autowired
    private EmpService empService;

    @GetMapping
    public Result page(EmpQueryParam empQueryParam) {
        log.info("条件分页查询，参数：{}", empQueryParam);
        PageResult pageResult = empService.page(empQueryParam);
        return Result.success(pageResult);
    }
    @Log
    @DeleteMapping
    public Result delete( @RequestParam List<Integer> ids) {
        log.info("批量删除员工，ids：{}", ids);
        empService.delete(ids);
        return Result.success();
    }
    @Log
    @PostMapping
    public Result insert( @RequestBody Emp emp) {
        log.info("新增员工，参数：{}", emp);
        empService.save(emp);
        return Result.success();
    }
    @Log
    @PutMapping
    public Result update(@RequestBody Emp emp) {
        log.info("修改员工信息：{}", emp);
        empService.update(emp);
        return Result.success();
    }
}