package www.njtech.tliaswebmanagement.service;



import org.springframework.transaction.annotation.Transactional;
import www.njtech.tliaswebmanagement.pojo.Emp;
import www.njtech.tliaswebmanagement.pojo.EmpQueryParam;
import www.njtech.tliaswebmanagement.pojo.LoginInfo;
import www.njtech.tliaswebmanagement.pojo.PageResult;

import java.util.List;

public interface EmpService {
    PageResult page(EmpQueryParam empQueryParam);

    @Transactional
        // 事务控制：两张表要么同时保存成功，要么一起回滚
    void save(Emp emp);

    void delete(List<Integer> ids);
        // 1. 批量删除员工基本信息
        void update(Emp emp);

        LoginInfo login(Emp emp);
    ;
}