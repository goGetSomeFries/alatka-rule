package com.alatka.rule.core.support.aviator.function;

import com.alatka.rule.core.support.InnerConstant;
import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.type.AviatorBoolean;
import com.googlecode.aviator.runtime.type.AviatorObject;

import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * aviatorScript 结束规则判断函数
 *
 * @author whocares
 */
public class ExitFunction extends AbstractFunction {

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1) {
        if (!(arg1 instanceof AviatorBoolean)) {
            throw new IllegalArgumentException("Argument must be boolean");
        }
        AtomicBoolean atomic = (AtomicBoolean) env.get(InnerConstant.META_EXIT_FLAG);
        AviatorBoolean aviatorBoolean = (AviatorBoolean) arg1;
        atomic.set(aviatorBoolean.getBooleanValue());
        return aviatorBoolean;
    }

    @Override
    public String getName() {
        return "alatka.exit";
    }
}
