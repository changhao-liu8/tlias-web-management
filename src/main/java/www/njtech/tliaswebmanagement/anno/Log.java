package www.njtech.tliaswebmanagement.anno;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)          // 元注解1：规定 @Log 只能贴在“方法”上
@Retention(RetentionPolicy.RUNTIME)  // 元注解2：规定 @Log 在程序运行时依然保留（这样 AOP 才能扫描到）
public @interface Log {
}
