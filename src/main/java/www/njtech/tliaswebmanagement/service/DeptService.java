package www.njtech.tliaswebmanagement.service;

import www.njtech.tliaswebmanagement.pojo.Dept;
import www.njtech.tliaswebmanagement.pojo.DeptQuery;
import www.njtech.tliaswebmanagement.pojo.PageResult;

import java.util.List;

public interface DeptService {
    List<Dept> findall();

    void delete(Integer id);

    void add(Dept dept);

    Dept getById(Integer id);

    void update(Dept dept);

    PageResult findPage(DeptQuery query);
}
