package www.njtech.tliaswebmanagement.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import www.njtech.tliaswebmanagement.pojo.Result;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler
    public Result handelException(Exception e){
    log.info("发生了未知错误",e);
    return Result.error("出错了请联系管理员");
    }

    @ExceptionHandler
    public Result handelDuplicateException(DuplicateKeyException e){
        log.info("发生错误啦");
        String message = e.getMessage();
        int i = message.indexOf("Duplicate entry");
        String errmsg = message.substring(i);
        String[] arr = errmsg.split("");
        return  Result.error(arr[2]+"已存在");

    }
}
