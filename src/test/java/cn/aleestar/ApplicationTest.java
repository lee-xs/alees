package cn.aleestar;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.web.client.RestTemplate;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
public class ApplicationTest {

    @Autowired
    private RestTemplate restTemplate;

    @Test
    public void date(){
        Date date = new Date();
        System.out.println(date);
        System.out.println(date.getTime());
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        System.out.println(sdf.format(date));
    }

    @Test
    public void baiduInclude(){
        String apiUrl = "http://data.zz.baidu.com/urls?site=https://www.aleestar.cn&token=oT58KgQL6TlvmQC0";
        List<String> urlList = new ArrayList<>();
        urlList.add("https://www.aleestar.cn/100.html");
        urlList.add("https://www.aleestar.cn/99.html");
        urlList.add("https://www.aleestar.cn/98.html");
        StringBuffer urlBuffer = new StringBuffer();
        for (String s : urlList) {
            urlBuffer.append(s + "\n");
        }
        System.out.println(urlBuffer.toString());
        HttpHeaders headers = new HttpHeaders();
        headers.add("Host", "data.zz.baidu.com");
        headers.add("User-Agent", "curl/7.12.1");
        headers.add("Content-Length", "83");
        headers.add("Content-Type", "text/plain");
        HttpEntity<String> entity = new HttpEntity<String>(urlBuffer.toString(), headers);
        String result = restTemplate.postForObject(apiUrl, entity, String.class);
        System.out.println(result);
    }

}
