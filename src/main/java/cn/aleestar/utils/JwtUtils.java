package cn.aleestar.utils;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTDecodeException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import lombok.extern.slf4j.Slf4j;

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
     * Token有效时长 单位 ms 设置5分钟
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
                .withClaim("username", username) //附带username信息
                .withExpiresAt(new Date(System.currentTimeMillis() + MAXAGE)) //到期时间
                .sign(algorithm); //创建一个新的JWT，并使用给定的算法进行标记
    }

    /**
     * 验证Token
     * @param token
     * @return
     */
    public static boolean verify(String token, String username){
        Algorithm algorithm = Algorithm.HMAC256(SECRET);
        try{
            JWTVerifier jwtVerifier = JWT.require(algorithm).withClaim("username", username).build();
            //验证 token
            DecodedJWT jwt = jwtVerifier.verify(token);
            return true;
        }catch (JWTVerificationException e){
            log.error("Token验证不通过");
            return false;
        }
    }

    /**
     * 获得token中的信息，无需secret解密也能获得
     * @param token
     * @return
     */
    public static String getUsername(String token){
        try{
            DecodedJWT jwt = JWT.decode(token);
            return jwt.getClaim("username").asString();
        }catch (JWTDecodeException e){
            return null;
        }
    }

}
