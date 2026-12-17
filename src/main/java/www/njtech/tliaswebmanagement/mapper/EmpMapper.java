package www.njtech.tliaswebmanagement.mapper;

import org.apache.ibatis.annotations.*;
import www.njtech.tliaswebmanagement.pojo.Emp;
import www.njtech.tliaswebmanagement.pojo.EmpQueryParam;

import java.util.List;

@Mapper
public interface EmpMapper {

    /**
     * 查询所有员工及其所属部门名称
     */

    List<Emp> list(EmpQueryParam empQueryParam);

    @Options(useGeneratedKeys = true, keyProperty = "id")//获取自增主键
    @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time) " +
            "values (#{username}, #{name}, #{gender}, #{phone}, #{job}, #{salary}, #{image}, #{entryDate}, #{deptId}, #{createTime}, #{updateTime})")
    void insert(Emp emp);

    void deleteByIds(@Param("ids") List<Integer> ids);

    void update(Emp emp);

    @Select("select id, username, name from emp where username = #{username} and password = #{password}")
    Emp selectByUsernameAndPassword(Emp emp);

}
