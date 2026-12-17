package www.njtech.tliaswebmanagement.pojo;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Data
public class DeptQuery {
    private String name;
    private Integer pageNum;
    private Integer id;
    private Integer page = 1;        // 页码，默认第 1 页
    private Integer pageSize = 10;   // 每页条数，默认 10 条
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateEndTime;
}
