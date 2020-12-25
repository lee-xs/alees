package cn.aleestar;

import cn.aleestar.entity.Article;
import cn.aleestar.mapper.ArticleMapper;
import cn.aleestar.utils.HtmlTagFiltrationUtils;
import cn.aleestar.utils.SnowFlakeUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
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
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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

    @Test
    public void nbsp(){
        String nbsp = "&nbsp;";
        String str = "哈哈哈哈哈&nbsp;哈哈哈哈哈打扫&nbsp;垃圾额&nbsp;的企鹅;";

        Pattern p_script = Pattern.compile(nbsp, Pattern.CASE_INSENSITIVE);
        Matcher m_script = p_script.matcher(str);
        str = m_script.replaceAll("");// 过滤script标签

        System.err.println(str);
    }

    @Test
    public void snowFlake(){
        for(int i = 10; i > 0; i--){
            System.err.println(SnowFlakeUtils.nextId());
        }
    }

    @Autowired
    private ArticleMapper articleMapper;

    @Test
    public void setCharecter(){
        List<Article> articleList = articleMapper.selectList(new QueryWrapper<Article>());
        System.err.println(articleList.size());
        articleList.forEach(article -> {
            String html = HtmlTagFiltrationUtils.filterHtmlTag(article.getHtml());
            article.setCharecter(html.length());
            articleMapper.updateById(article);
        });
    }

}
