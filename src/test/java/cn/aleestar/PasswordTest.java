package cn.aleestar;

import org.apache.shiro.crypto.hash.SimpleHash;
import org.apache.shiro.util.ByteSource;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.UUID;

@RunWith(SpringRunner.class)
@SpringBootTest
public class PasswordTest {

    @Test
    public void password(){
        String hash = "MD5";
        String password = "adminroot";
        String uuid = UUID.randomUUID().toString().replace("-", "");
        ByteSource salt = ByteSource.Util.bytes(uuid);
        Integer num = 10;
        SimpleHash simpleHash = new SimpleHash(hash, password, salt, num);
        System.out.println("uuid => " + uuid);
        System.out.println("password => " + simpleHash.toString());
    }

}
