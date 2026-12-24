package www.njtech.tliaswebmanagement;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {

    /**
     * 1. 生成 JWT 令牌（和视频截图完全一致）
     */
    @Test
    public void  testGenerateJwt() {
        Map<String,Object> dataMap = new HashMap<>();
        final String SIGN_KEY = "demoTestJwtSecretKey";;
        final Long EXPIRE = 43200000L;
        dataMap.put("id",1);
        dataMap.put("username","admin");
        String jwt = Jwts.builder()
                .addClaims(dataMap)
                .signWith(SignatureAlgorithm.HS256, SIGN_KEY)
                .compact();
        System.out.println(jwt);

    }


    /**
     * 2. 校验并解析 JWT 令牌
     */
    @Test
    public void testParseJwt() {
        // 先运行上面的 testGenerateJwt()，把控制台打印出的那串字符粘贴到下面引号里
        String token = "eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJhZG1pbiJ9.Za2jRPrAVjF-590WGCssK2w2_Twl9jKymEq7lrt1KyA";

        Claims claims = Jwts.parser()
                .setSigningKey("demoTestJwtSecretKey") // 密钥必须和生成时一模一样
                .parseClaimsJws(token)         // 校验签名和过期时间（非法会直接报错）
                .getBody();                    // 取出当初存进去的 dataMap 数据

        System.out.println(claims);
    }
}