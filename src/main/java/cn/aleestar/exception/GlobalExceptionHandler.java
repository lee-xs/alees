package cn.aleestar.exception;

import cn.aleestar.dto.Response;
import cn.aleestar.enums.HttpExceptionEnum;
import cn.aleestar.enums.ResponseEnum;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.UnauthorizedException;
import org.springframework.beans.ConversionNotSupportedException;
import org.springframework.beans.TypeMismatchException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.converter.HttpMessageNotWritableException;
import org.springframework.web.HttpMediaTypeNotAcceptableException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingPathVariableException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.ServletRequestBindingException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.context.request.async.AsyncRequestTimeoutException;
import org.springframework.web.multipart.support.MissingServletRequestPartException;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.net.BindException;

@Slf4j
@ResponseBody
//@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 不支持当前请求方法
     * @return
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public Response httpRequestMethodNotSupportedException(){
        return Response.info(HttpExceptionEnum.NOT_SUPPORTED_METHOD_EXCEPTION);
    }

    /**
     * 不支持当前媒体类型
     * @return
     */
    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public Response httpMediaTypeNotSupportedException(){
        return Response.info(HttpExceptionEnum.NOT_SUPPORTED_MEDIA_TYPE_EXCEPTION);
    }

    /**
     * 缺少请求参数
     * @return
     */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public Response missingServletRequestParameterException(){
        return Response.info(HttpExceptionEnum.MISSING_SERVLET_REQUEST_PARAMETER_EXCEPTION);
    }

    /**
     * 参数解析失败
     * @return
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public Response httpMessageNotReadableException(){
        return Response.info(HttpExceptionEnum.NOT_READABLE_HTTP_MESSAGE_EXCEPTION);
    }

    /**
     * 参数验证失败
     * @return
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Response methodArgumentNotValidException(){
        return Response.info(HttpExceptionEnum.NOT_VALID_METHOD_ARGUMENT_EXCEPTION);
    }

    /**
     * 参数绑定失败
     * @return
     */
    @ExceptionHandler(BindException.class)
    public Response bindException(){
        return Response.info(HttpExceptionEnum.BIND_EXCEPTION);
    }

    /**
     * 页面不存在
     * @return
     */
    @ExceptionHandler(NoHandlerFoundException.class)
    public Response noHandlerFoundException(){
        return Response.info(HttpExceptionEnum.NO_HANDLER_FOUND_EXCEPTION);
    }

    /**
     * 不接受的媒体类型异常
     * @return
     */
    @ExceptionHandler(HttpMediaTypeNotAcceptableException.class)
    public Response httpMediaTypeNotAcceptableException(){
        return Response.info(HttpExceptionEnum.NOT_ACCEPTABLE_MEDIA_TYPE_EXCEPTION);
    }

    /**
     * 丢失URL实例变量异常
     * @return
     */
    @ExceptionHandler(MissingPathVariableException.class)
    public Response missingPathVariableException(){
        return Response.info(HttpExceptionEnum.MISSING_PATH_VARIABLE);
    }

    /**
     * 请求参数绑定异常
     * @return
     */
    @ExceptionHandler(ServletRequestBindingException.class)
    public Response servletRequestBindingException(){
        return Response.info(HttpExceptionEnum.SERVLET_REQUEST_BINDING_EXCEPTION);
    }

    /**
     * 不支持的参数转化异常
     * @return
     */
    @ExceptionHandler(ConversionNotSupportedException.class)
    public Response conversionNotSupportedException(){
        return Response.info(HttpExceptionEnum.NOT_SUPPORT_CONVERSION_EXCEPTION);
    }

    /**
     * 类型不匹配异常
     * @return
     */
    @ExceptionHandler(TypeMismatchException.class)
    public Response typeMismatchException(){
        return Response.info(HttpExceptionEnum.TYPE_MISMATCH_EXCEPTION);
    }

    /**
     * Http消息不可写异常
     * @return
     */
    @ExceptionHandler(HttpMessageNotWritableException.class)
    public Response httpMessageNotWritableException(){
        return Response.info(HttpExceptionEnum.NOT_WRITABLE_HTTP_MESSAGE_EXCEPTION);
    }

    /**
     * 缺少Servlet请求部分异常
     * @return
     */
    @ExceptionHandler(MissingServletRequestPartException.class)
    public Response missingServletRequestPartException(){
        return Response.info(HttpExceptionEnum.MISSING_SERVLET_REQUEST_PART_EXCEPTION);
    }

    /**
     * 异步请求超时异常
     * @return
     */
    @ExceptionHandler(AsyncRequestTimeoutException.class)
    public Response asyncRequestTimeoutException(){
        return Response.info(HttpExceptionEnum.ASYNC_REQUEST_TIMEOUT_EXCEPTION);
    }

    /**
     * 系统出现未知异常
     * @return
     */
    @ExceptionHandler(Exception.class)
    public Response exception(){
        return Response.info(HttpExceptionEnum.SYSTEM_UNKNOWN_ERROR);
    }



    /**
     * 用户无操作权限
     * @return
     */
    @ExceptionHandler(UnauthorizedException.class)
    public Response unauthorizedException(){
        return Response.info(ResponseEnum.ERR);
    }

}
