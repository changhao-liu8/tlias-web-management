package www.njtech.tliaswebmanagement.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.Map;

public class JwtUtils {

    // 1. 把测试类里的局部变量提升为整个类共享的常量

    //private的常量，只能在类内部使用
    //final的常量，不能被修改，只能在定义时赋值一次
    //static的常量，可以在类内部和外部使用

    private static String loadSignKey() {
        String key = System.getenv("JWT_SECRET");
        if (key == null || key.isBlank()) {
            throw new IllegalStateException("未读到环境变量 JWT_SECRET，请检查 IDEA Run Configurations");
        }
        return key;
    }
    private static final Long EXPIRE = 43200000L; // 12小时（毫秒）

    /**
     * 对应你 JwtTest 里的 testGenerateJwt()
     * 把写死的 dataMap 改成方法参数 claims，谁调用谁传数据进来
     */
    public static String generateJwt(Map<String, Object> claims) {
        return Jwts.builder()
                .addClaims(claims)
                .signWith(SignatureAlgorithm.HS256, System.getenv("JWT_SECRET"))
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRE))
                .compact();
    }

    /**
     * 对应你 JwtTest 里的 testParseJwt()
     * 把写死的 token 字符串改成方法参数 jwt
     */
    // 2. 解析 JWT 令牌
    //Claims 是一个接口，用于表示 JWT 令牌的主体，即包含用户信息的 JSON 对象
    public static Claims parseJWT(String jwt) {
        //parser的作用是解析 JWT 令牌，返回一个 Claims 对象
        //setSigningKey(SIGN_KEY) 设置签名密钥，用于验证 JWT 令牌的签名
        //parseClaimsJws(jwt) 解析 JWT 令牌，返回一个 Claims 对象
        //getBody() 获取 Claims 对象的主体，即包含用户信息的 JSON 对象
        return Jwts.parser()
                .setSigningKey(System.getenv("JWT_SECRET"))
                .parseClaimsJws(jwt)
                .getBody();
    }
}
