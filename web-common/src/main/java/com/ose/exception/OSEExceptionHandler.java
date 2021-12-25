package com.ose.exception;

import cn.dev33.satoken.exception.NotLoginException;
import com.ose.utils.R;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 异常处理器
 */
@RestControllerAdvice
public class OSEExceptionHandler {
    private final Logger logger  = LoggerFactory.getLogger(OSEExceptionHandler.class);

    /**
     * 应用到所有@RequestMapping注解方法，在其执行之前初始化数据绑定器
     *
     * @param binder
     */
    @InitBinder
    public void initBinder(WebDataBinder binder) {
        System.out.println("请求有参数才进来");
    }

    /**
     * 把值绑定到Model中，使全局@RequestMapping可以获取到该值
     *
     * @param model
     */
    @ModelAttribute
    public void addAttributes(Model model) {
        //model.addAttribute("author", "嘟嘟MD");
    }

    /**
     * 自定义异常处理(业务异常)
     *
     * @param e
     * @return
     */
    @ExceptionHandler(OSEException.class)
    public Object handleOSSException(OSEException e) {
        R r = new R();
        r.put("code", ((OSEException) e).getCode());
        r.put("message", ((OSEException) e).getMsg());
        logger.error(e.getMessage(),e);
        return r;
    }

    /**
     * 登录异常处理
     *
     * @param e
     * @return
     */
    @ExceptionHandler(NotLoginException.class)
    public Object handleNotLoginException(NotLoginException e) {
        R r = new R();
        r.put("code", "5001");
        r.put("message", e.getMessage());
        logger.error(e.getMessage(),e);
        return r;
    }

    @ExceptionHandler({Exception.class})
    public R handleException(Exception e) {
        R r = new R();
        r.put("code", "500");
        r.put("message", e.getMessage());
        logger.error(e.getMessage(),e);
        return r;
    }
}
