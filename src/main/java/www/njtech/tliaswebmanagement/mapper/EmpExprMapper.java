package www.njtech.tliaswebmanagement.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import www.njtech.tliaswebmanagement.pojo.EmpExpr;

import java.util.List;

@Mapper
public interface EmpExprMapper {


    void insertBatch( @Param("exprList") List<EmpExpr> exprList);

    void deleteByEmpIds(@Param("empIds") List<Integer> empIds);
}
