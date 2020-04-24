package cn.aleestar.web.admin;

import cn.aleestar.dto.Response;
import cn.aleestar.enums.ResponseEnum;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/redis")
public class RedisController {

    @GetMapping
    @CacheEvict(value = "*", allEntries = true, beforeInvocation = true)
    public Response removeAll(){
        return Response.info(ResponseEnum.OK);
    }

}
