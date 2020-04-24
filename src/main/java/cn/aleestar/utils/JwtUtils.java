package cn.aleestar.utils;

import cn.aleestar.entity.Admin;
import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import lombok.extern.slf4j.Slf4j;

import java.io.UnsupportedEncodingException;
import java.util.Base64;
import java.util.Calendar;
import java.util.Date;

/**
 * 生成jwt token工具类
 */
@Slf4j
public class JwtUtils {

    /**
     * 签名密匙（唯一密匙，可以用密码作为密匙）
     */
    private static final String SECRET = "token-secret";

    /**
     * Token有效时长 单位 ms
     */
    private static final long MAXAGE = 1000 * 60 * 5;

    /**
     * 生成加密后的Token
     * @param username 载体username信息
     * @return
     */
    public static String sign(String username){
        Algorithm algorithm = Algorithm.HMAC256(SECRET);
        return JWT.create()
                .withClaim("username", username)
                .withExpiresAt(new Date(System.currentTimeMillis() + MAXAGE)) //到期时间
                .sign(algorithm);
    }

    /**
     * 验证Token
     * @param token
     * @return
     */
    public static boolean verify(String token){
        Algorithm algorithm = Algorithm.HMAC256(SECRET);
        try{
            JWTVerifier jwtVerifier = JWT.require(algorithm).build();
            DecodedJWT jwt = jwtVerifier.verify(token);
            return true;
        }catch (JWTVerificationException e){
            log.error("Token验证不通过");
            return false;
        }
    }

}
