package cn.aleestar;

import cn.aleestar.mapper.AdminMapper;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
@SuppressWarnings("all")
public class MapperTest {

    @Autowired
    private AdminMapper adminMapper;

    @Test
    public void AdminMapperTest(){

    }

}
