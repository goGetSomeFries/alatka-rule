package com.alatka.rule.admin.support;

import com.alatka.common.admin.support.AbstractControllerExceptionHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Component("ruleControllerExceptionHandler")
@RestControllerAdvice(basePackages = "com.alatka.rule.admin")
public class ControllerExceptionHandler extends AbstractControllerExceptionHandler {

}
