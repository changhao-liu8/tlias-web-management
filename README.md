# tlias-web-management

基于 **Java 17 + Spring Boot + MyBatis + MySQL + Redis** 构建的内部教学与员工管理后端系统，覆盖部门与员工维护、多段工作经历关联事务、JWT 无状态鉴权、AOP 操作日志审计与缓存防护实践。

## 核心功能与技术亮点

- **多表事务与动态 SQL**：员工主表与多段工作经历子表一对多维护，使用 `useGeneratedKeys` 回填主键、`<foreach>` 批量写入及 `<if>/<set>` 动态更新，结合 `@Transactional` 保障事务一致性。
- **无状态鉴权与门禁拦截**：封装 `JwtUtils`（HS256 签名与校验），通过 `TokenInterceptor` 统一拦截未携带、篡改或过期令牌（`/login` 放行）。
- **AOP + ThreadLocal 操作审计**：自定义 `@Log` 注解配合 `OperateLogAspect` 环绕切面无侵入采集操作耗时与参数；通过 `ThreadLocal`（`CurrentHolder`）跨层传递操作人 ID 并在请求结束后清理，防止线程复用导致的数据串号与内存泄漏。
- **Redis 缓存防护** *(若对应分支已包含)*：部门查询采用旁路缓存（`StringRedisTemplate`），配合随机 TTL 打散过期时间（防雪崩）、空值短 TTL（防穿透）与 `try-catch` 降级，增删改时清理旧缓存。
- **全局异常治理**：基于 `@RestControllerAdvice` 统一捕获业务与数据库异常并输出规范 JSON 响应。

## 环境与启动方式

1. 准备 JDK 17、MySQL（导入 `tlias` 库表）及 Redis（默认 `localhost:6379`）。
2. 请勿硬编码敏感信息，在 IDEA `Run Configurations -> Environment variables` 或系统环境中配置：
   ```text
   MYSQL_PASSWORD=<your-mysql-password>
   JWT_SECRET=<your-jwt-secret>
   ```
3. 启动 `TliasWebManagementApplication`，使用 Apifox 调试 `/login` 及各业务接口。