package com.alatka.rule.core.datasource;

import com.alatka.rule.core.context.RuleDataSourceDefinition;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AbstractExternalDataSourceTest {

    @Test
    @DisplayName("getWithConfig()")
    void test01() {
        TestExternalDataSource externalDataSource = new TestExternalDataSource();
        Assertions.assertThrows(IllegalArgumentException.class, () -> externalDataSource.getWithConfig(Collections.EMPTY_MAP, "card"));
        Assertions.assertThrows(IllegalArgumentException.class, () -> externalDataSource.getWithConfig(Collections.singletonMap("card", ""), "card"));
        Assertions.assertEquals("abc", externalDataSource.getWithConfig(Collections.singletonMap("card", "abc"), "card"));
    }

    @Test
    @DisplayName("buildContext() 返回结果跟入参 paramContext 实例比较")
    void test02() {
        AbstractExternalDataSource externalDataSource = new TestExternalDataSource();
        RuleDataSourceDefinition definition = new RuleDataSourceDefinition();
        definition.setScope(RuleDataSourceDefinition.Scope.rule);
        Map<String, Object> paramContext = new HashMap<>();
        paramContext.put("ds_children_medicine_list", Collections.EMPTY_LIST);

        Map<String, Object> result1 = externalDataSource.buildContext(definition, paramContext, Collections.EMPTY_MAP);
        Assertions.assertNotSame(result1, paramContext);
        Assertions.assertEquals(paramContext, result1);

        definition.setScope(RuleDataSourceDefinition.Scope.request);
        Map<String, Object> result2 = externalDataSource.buildContext(definition, paramContext, Collections.EMPTY_MAP);
        Assertions.assertSame(result2, paramContext);
    }

    @Test
    @DisplayName("buildContext() 存在查找的 RuleDataSourceDefinition#getId()")
    void test03() {
        AbstractExternalDataSource externalDataSource = new TestExternalDataSource();
        RuleDataSourceDefinition definition = new RuleDataSourceDefinition();
        definition.setId("ds_children_medicine_list");
        definition.setScope(RuleDataSourceDefinition.Scope.request);
        Map<String, Object> paramContext = new HashMap<>();
        List dsList = Collections.EMPTY_LIST;
        paramContext.put("ds_children_medicine_list", dsList);

        Map<String, Object> result = externalDataSource.buildContext(definition, paramContext, Collections.EMPTY_MAP);
        Assertions.assertSame(dsList, result.get("ds_children_medicine_list"));
    }

    @Test
    @DisplayName("buildContext() 不存在查找的 RuleDataSourceDefinition#getId()")
    void test04() {
        AbstractExternalDataSource externalDataSource = Mockito.spy(new TestExternalDataSource());
        Object object1 = new Object();
        Mockito.doReturn(object1).when(externalDataSource).doBuildContext(Mockito.nullable(Map.class), Mockito.nullable(Map.class));
        RuleDataSourceDefinition definition = new RuleDataSourceDefinition();
        definition.setId("ds_children_medicine_list");
        definition.setScope(RuleDataSourceDefinition.Scope.request);
        Map<String, Object> paramContext = new HashMap<>();

        Map<String, Object> result1 = externalDataSource.buildContext(definition, paramContext, Collections.EMPTY_MAP);
        Assertions.assertSame(object1, result1.get("ds_children_medicine_list"));

        Object object2 = new Object();
        Mockito.doReturn(object2).when(externalDataSource).doBuildContext(Mockito.nullable(Map.class), Mockito.nullable(Map.class));
        definition.setScope(RuleDataSourceDefinition.Scope.global);
        definition.setId("ds_older_adults_medicine_list");

        Map<String, Object> globalScopeData = new HashMap<>();
        Map<String, Object> result2 = externalDataSource.buildContext(definition, paramContext, globalScopeData);
        Assertions.assertSame(object2, result2.get("ds_older_adults_medicine_list"));
        Assertions.assertSame(object2, globalScopeData.get("ds_older_adults_medicine_list"));

        definition.setId("ds_sys_switch");
        Object object3 = new Object();
        globalScopeData.put("ds_sys_switch", object3);
        Map<String, Object> result3 = externalDataSource.buildContext(definition, paramContext, globalScopeData);
        Assertions.assertSame(object3, result2.get("ds_sys_switch"));
    }

    static class TestExternalDataSource extends AbstractExternalDataSource {

        @Override
        protected Object doBuildContext(Map<String, String> config, Map<String, Object> paramContext) {
            return null;
        }

        @Override
        public RuleDataSourceDefinition.Type type() {
            return null;
        }
    }
}
