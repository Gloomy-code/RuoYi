package com.ruoyi.annotation;

import com.ruoyi.enums.BusinessType;

import java.lang.annotation.*;

/**
 * 自定义操作日志注解
 *
 * @author ruoyi
 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Log {

    /** 模块 */
    String title() default "";

    /** 功能类型 */
    BusinessType businessType() default BusinessType.OTHER;

    /** 是否保存请求参数 */
    boolean isSaveRequestData() default true;

    /** 是否保存响应参数 */
    boolean isSaveResponseData() default true;

    /** 排除指定的请求参数 */
    String[] excludeParamNames() default {};
}
