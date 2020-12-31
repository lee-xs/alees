package cn.aleestar.dto;


import cn.aleestar.enums.HttpExceptionEnum;
import cn.aleestar.enums.ResponseEnum;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@ToString
@Accessors(chain = true)
public class Response {

    //状态
    private Integer code;

    //消息
    private String message;

    //数据
    private Object data;

    /**==================== 构造方法 ====================*/

    public Response(ResponseEnum responseEnum){
        this.code = responseEnum.getCode();
        this.message = responseEnum.getMessage();
    }

    public Response(ResponseEnum responseEnum, Object data){
        this(responseEnum);
        this.data = data;
    }

    public Response(Integer code, String message){
        this.code = code;
        this.message = message;
    }

    public Response(Integer code, Object data){
        this.code = code;
        this.data = data;
    }

    public Response(Integer code, String message, Object data){
        this(code, message);
        this.data = data;
    }

    /**==================== 静态返回信息方法 ====================*/

    public static Response info(ResponseEnum responseEnum){
        return new Response(responseEnum);
    }

    public static Response info(ResponseEnum responseEnum, Object data){
        return new Response(responseEnum, data);
    }

    public static Response info(Integer code, String message){
        return new Response(code, message);
    }

    public static Response info(Integer code, Object data){
        return new Response(code, data);
    }

    public static Response ok(){
        return new Response(ResponseEnum.OK);
    }

    public static Response ok(Object data){
        return new Response(ResponseEnum.OK, data);
    }

    public static Response err(){
        return new Response(ResponseEnum.ERR);
    }

    public static Response err(String message){
        return new Response(ResponseStatus.ERR, message);
    }

    /**==================== 返回异常信息 ====================*/

    public static Response info(HttpExceptionEnum httpExceptionEnum){
        return new Response(httpExceptionEnum.getStatus(), httpExceptionEnum.getInfo());
    }

}
