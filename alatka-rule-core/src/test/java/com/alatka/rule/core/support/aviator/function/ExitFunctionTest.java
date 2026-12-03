package com.alatka.rule.core.support.aviator.function;

import com.alatka.rule.core.support.InnerConstant;
import com.googlecode.aviator.runtime.type.AviatorBoolean;
import com.googlecode.aviator.runtime.type.AviatorDouble;
import com.googlecode.aviator.runtime.type.AviatorObject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class ExitFunctionTest {

    @Test
    @DisplayName("getName()")
    public void test01() {
        ExitFunction function = new ExitFunction();
        Assertions.assertEquals("alatka.exit", function.getName());
    }

    @Test
    @DisplayName("call()")
    public void test02() {
        ExitFunction function = new ExitFunction();
        Map<String, Object> env = new HashMap<>();

        Assertions.assertThrows(IllegalArgumentException.class,
                () -> function.call(env, new AviatorDouble(10)), "Argument must be boolean");
        env.put(InnerConstant.META_EXIT_FLAG, new AtomicBoolean(false));
        AviatorObject call1 = function.call(env, AviatorBoolean.TRUE);
        Assertions.assertEquals(AviatorBoolean.TRUE, call1);
        AtomicBoolean actual = (AtomicBoolean) env.get(InnerConstant.META_EXIT_FLAG);
        Assertions.assertEquals(true, actual.get());
        AviatorObject call2 = function.call(env, AviatorBoolean.FALSE);
        Assertions.assertEquals(AviatorBoolean.FALSE, call2);
        Assertions.assertEquals(false, actual.get());
    }
}
