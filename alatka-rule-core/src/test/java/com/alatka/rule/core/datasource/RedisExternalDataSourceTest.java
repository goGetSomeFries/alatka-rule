package com.alatka.rule.core.datasource;

import com.alatka.rule.core.context.RuleDataSourceDefinition;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.data.redis.core.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RedisExternalDataSourceTest {

    @Test
    @DisplayName("constructor() type()")
    void test01() {
        RedisTemplate redisTemplate = Mockito.mock(RedisTemplate.class);
        ExternalDataSource externalDataSource = new RedisExternalDataSource(redisTemplate);
        Assertions.assertSame(RuleDataSourceDefinition.Type.redis, externalDataSource.type());
    }

    @Test
    @DisplayName("doBuildContext()")
    void test02() {
        RedisTemplate<Object, Object> redisTemplate = Mockito.mock(RedisTemplate.class);
        ListOperations<Object, Object> listOperations = Mockito.mock(ListOperations.class);
        ValueOperations<Object, Object> valueOperations = Mockito.mock(ValueOperations.class);
        HashOperations<Object, Object, Object> hashOperations = Mockito.mock(HashOperations.class);
        SetOperations<Object, Object> setOperations = Mockito.mock(SetOperations.class);
        Mockito.when(redisTemplate.opsForList()).thenReturn(listOperations);
        Mockito.when(redisTemplate.opsForValue()).thenReturn(valueOperations);
        Mockito.when(redisTemplate.opsForHash()).thenReturn(hashOperations);
        Mockito.when(redisTemplate.opsForSet()).thenReturn(setOperations);
        Mockito.when(listOperations.range(Mockito.any(), Mockito.anyLong(), Mockito.anyLong())).thenReturn(Collections.emptyList());
        Mockito.when(valueOperations.get(Mockito.any())).thenReturn("1234");
        Mockito.when(hashOperations.get(Mockito.any(), Mockito.any())).thenReturn("AAAAAA");
        Mockito.when(setOperations.isMember(Mockito.any(), Mockito.any(Object.class))).thenReturn(true);
        RedisExternalDataSource externalDataSource = new RedisExternalDataSource(redisTemplate);

        Map<String, String> config = new HashMap<>();
        IllegalArgumentException exception1 = Assertions.assertThrows(IllegalArgumentException.class, () -> externalDataSource.doBuildContext(config, null));
        Assertions.assertEquals("type is required", exception1.getMessage());

        config.put("type", "");
        IllegalArgumentException exception2 = Assertions.assertThrows(IllegalArgumentException.class, () -> externalDataSource.doBuildContext(config, null));
        Assertions.assertEquals("type is required", exception2.getMessage());

        config.put("type", "list");
        IllegalArgumentException exception3 = Assertions.assertThrows(IllegalArgumentException.class, () -> externalDataSource.doBuildContext(config, null));
        Assertions.assertEquals("key is required", exception3.getMessage());

        config.put("key", "");
        IllegalArgumentException exception4 = Assertions.assertThrows(IllegalArgumentException.class, () -> externalDataSource.doBuildContext(config, null));
        Assertions.assertEquals("key is required", exception4.getMessage());

        config.put("key", "xxxx");
        Assertions.assertInstanceOf(List.class, externalDataSource.doBuildContext(config, null));

        config.put("type", "string");
        Assertions.assertEquals("1234", externalDataSource.doBuildContext(config, null));

        config.put("type", "hash");
        IllegalArgumentException exception5 = Assertions.assertThrows(IllegalArgumentException.class, () -> externalDataSource.doBuildContext(config, null));
        Assertions.assertEquals("hashKey is required", exception5.getMessage());

        config.put("hashKey", "");
        IllegalArgumentException exception6 = Assertions.assertThrows(IllegalArgumentException.class, () -> externalDataSource.doBuildContext(config, null));
        Assertions.assertEquals("hashKey is required", exception6.getMessage());

        config.put("hashKey", "v_card");
        Assertions.assertNull(externalDataSource.doBuildContext(config, Collections.emptyMap()));

        Assertions.assertEquals("AAAAAA", externalDataSource.doBuildContext(config, Collections.singletonMap("v_card", "testing")));

        config.put("type", "set");
        IllegalArgumentException exception7 = Assertions.assertThrows(IllegalArgumentException.class, () -> externalDataSource.doBuildContext(config, null));
        Assertions.assertEquals("setValue is required", exception7.getMessage());

        config.put("setValue", "");
        IllegalArgumentException exception8 = Assertions.assertThrows(IllegalArgumentException.class, () -> externalDataSource.doBuildContext(config, null));
        Assertions.assertEquals("setValue is required", exception8.getMessage());

        config.put("setValue", "v_card");
        Assertions.assertNull(externalDataSource.doBuildContext(config, Collections.emptyMap()));

        Assertions.assertTrue((Boolean) externalDataSource.doBuildContext(config, Collections.singletonMap("v_card", "testing")));
    }
}
