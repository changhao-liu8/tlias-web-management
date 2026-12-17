package www.njtech.tliaswebmanagement.pojo;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
public class EmpQueryParam {
    private Integer page = 1;        // 页码，默认第 1 页
    private Integer pageSize = 10;   // 每页条数，默认 10 条
    private String name;             // 姓名（模糊匹配）
    private Integer gender;          // 性别（1:男, 2:女）

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate begin;         // 入职开始时间

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate end;           // 入职结束时间
}