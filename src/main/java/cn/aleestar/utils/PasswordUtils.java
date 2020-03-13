package cn.aleestar.utils;

import org.apache.shiro.crypto.hash.SimpleHash;
import org.apache.shiro.util.ByteSource;

/**
 * 加密工具类
 */
public class PasswordUtils {

    /**
     * 加密方法
     */
    private static final String HASH = "MD5";

    /**
     * 加密次数
     */
    private static final Integer NUMBER = 10;

    /**
     * 生成加密后的密码
     * @param uuid
     * @param password
     * @return
     */
    public static String encryption(String uuid, String password){
        ByteSource salt = ByteSource.Util.bytes(uuid);
        SimpleHash simpleHash = new SimpleHash(HASH, password, salt, NUMBER);
        return simpleHash.toString();
    }

}
