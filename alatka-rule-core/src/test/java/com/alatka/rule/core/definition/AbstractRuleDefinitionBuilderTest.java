package com.alatka.rule.core.definition;

import com.alatka.rule.core.context.*;
import com.alatka.rule.core.support.FileWrapper;
import com.alatka.rule.core.util.FileUtil;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.internal.util.reflection.ReflectionMemberAccessor;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.*;

@ExtendWith(MockitoExtension.class)
public class AbstractRuleDefinitionBuilderTest {

    @Spy
    private YamlRuleDefinitionBuilder builder = new YamlRuleDefinitionBuilder();

    @Test
    @DisplayName("preProcess(Object)")
    void test01() {
        FileWrapper fileWrapper = Mockito.mock(FileWrapper.class);
        Mockito.doNothing().doThrow(RuntimeException.class).when(builder).doPreProcess(fileWrapper);

        Assertions.assertDoesNotThrow(() -> invoke("preProcess", builder, new Class<?>[]{Object.class}, fileWrapper));
        Assertions.assertThrows(RuntimeException.class, () -> invoke("preProcess", builder, new Class<?>[]{Object.class}, fileWrapper));
    }

    @Test
    @DisplayName("buildRuleGroupDefinition(Object)")
    void test02() throws Throwable {
        Map<String, Object> map = new HashMap<>();
        FileWrapper fileWrapper = Mockito.mock(FileWrapper.class);
        Mockito.doReturn(map).when(builder).doBuildRuleGroupDefinition(fileWrapper);

        {
            RuntimeException exception = Assertions.assertThrows(RuntimeException.class, () -> invoke("buildRuleGroupDefinition", builder, new Class<?>[]{Object.class}, fileWrapper));
            Assertions.assertEquals("No such key: id", exception.getCause().getMessage());
        }
        {
            map.put("id", "MED");
            RuntimeException exception = Assertions.assertThrows(RuntimeException.class, () -> invoke("buildRuleGroupDefinition", builder, new Class<?>[]{Object.class}, fileWrapper));
            Assertions.assertEquals("No such key: name", exception.getCause().getMessage());
        }
        {
            map.put("name", "医药");
            RuntimeException exception = Assertions.assertThrows(RuntimeException.class, () -> invoke("buildRuleGroupDefinition", builder, new Class<?>[]{Object.class}, fileWrapper));
            Assertions.assertEquals("No such key: type", exception.getCause().getMessage());
        }
        {
            map.put("type", "all");
            RuleGroupDefinition result = (RuleGroupDefinition) invoke("buildRuleGroupDefinition", builder, new Class<?>[]{Object.class}, fileWrapper);
            Assertions.assertEquals("MED", result.getId());
            Assertions.assertEquals("医药", result.getName());
            Assertions.assertEquals(RuleGroupDefinition.Type.all, result.getType());
            Assertions.assertEquals(true, result.isEnabled());
        }
        {
            map.put("enabled", true);
            RuleGroupDefinition result = (RuleGroupDefinition) invoke("buildRuleGroupDefinition", builder, new Class<?>[]{Object.class}, fileWrapper);
            Assertions.assertEquals(true, result.isEnabled());
        }
        {
            map.put("enabled", false);
            RuleGroupDefinition result = (RuleGroupDefinition) invoke("buildRuleGroupDefinition", builder, new Class<?>[]{Object.class}, fileWrapper);
            Assertions.assertEquals(false, result.isEnabled());
        }
    }

    @Test
    @DisplayName("buildRuleDataSourceDefinition(Map<String, Object>)")
    void test03() throws Throwable {
        Map<String, Object> map = new HashMap<>();
        {
            RuntimeException exception = Assertions.assertThrows(RuntimeException.class, () -> invoke("buildRuleDataSourceDefinition", builder, new Class<?>[]{Map.class}, map));
            Assertions.assertEquals("No such key: id", exception.getCause().getMessage());
        }
        {
            map.put("id", "ds_sys_param_list");
            RuntimeException exception = Assertions.assertThrows(RuntimeException.class, () -> invoke("buildRuleDataSourceDefinition", builder, new Class<?>[]{Map.class}, map));
            Assertions.assertEquals("No such key: name", exception.getCause().getMessage());
        }
        {
            map.put("name", "系统参数");
            RuntimeException exception = Assertions.assertThrows(RuntimeException.class, () -> invoke("buildRuleDataSourceDefinition", builder, new Class<?>[]{Map.class}, map));
            Assertions.assertEquals("No such key: type", exception.getCause().getMessage());
        }
        {
            map.put("type", "current");
            RuntimeException exception = Assertions.assertThrows(RuntimeException.class, () -> invoke("buildRuleDataSourceDefinition", builder, new Class<?>[]{Map.class}, map));
            Assertions.assertEquals("No such key: config", exception.getCause().getMessage());
        }
        {
            Map<String, String> config = new HashMap<>();
            map.put("config", config);
            RuleDataSourceDefinition result = (RuleDataSourceDefinition) invoke("buildRuleDataSourceDefinition", builder, new Class<?>[]{Map.class}, map);
            Assertions.assertEquals("ds_sys_param_list", result.getId());
            Assertions.assertEquals("系统参数", result.getName());
            Assertions.assertSame(RuleDataSourceDefinition.Type.current, result.getType());
            Assertions.assertSame(config, result.getConfig());
            Assertions.assertEquals(true, result.isEnabled());
            Assertions.assertSame(RuleDataSourceDefinition.Scope.request, result.getScope());
        }
        {
            map.put("enabled", false);
            RuleDataSourceDefinition result = (RuleDataSourceDefinition) invoke("buildRuleDataSourceDefinition", builder, new Class<?>[]{Map.class}, map);
            Assertions.assertEquals(false, result.isEnabled());
        }
        {
            map.put("enabled", true);
            RuleDataSourceDefinition result = (RuleDataSourceDefinition) invoke("buildRuleDataSourceDefinition", builder, new Class<?>[]{Map.class}, map);
            Assertions.assertEquals(true, result.isEnabled());
        }
        {
            map.put("scope", "global");
            RuleDataSourceDefinition result = (RuleDataSourceDefinition) invoke("buildRuleDataSourceDefinition", builder, new Class<?>[]{Map.class}, map);
            Assertions.assertSame(RuleDataSourceDefinition.Scope.global, result.getScope());
        }
    }

    @Test
    @DisplayName("buildRuleDataSourceDefinitionMap(RuleGroupDefinition)")
    void test04() throws Throwable {
        {
            Map<String, Object> map1 = new HashMap<>();
            map1.put("id", "ds_sys_param_list");
            map1.put("name", "系统参数");
            map1.put("type", "current");
            Map<String, String> config1 = new HashMap<>();
            map1.put("config", config1);
            map1.put("enabled", true);
            map1.put("scope", "global");

            Map<String, Object> map2 = new HashMap<>();
            map2.put("id", "ds_medicine_list");
            map2.put("name", "药品列表");
            map2.put("type", "database");
            Map<String, String> config2 = new HashMap<>();
            map2.put("config", config2);
            map2.put("enabled", false);
            map2.put("scope", "global");

            List<Map<String, Object>> list = new ArrayList<>();
            list.add(map1);
            list.add(map2);
            RuleGroupDefinition ruleGroupDefinition = new RuleGroupDefinition();
            Mockito.doReturn(list).when(builder).doBuildRuleDataSourceDefinitions(ruleGroupDefinition);

            Map<String, RuleDataSourceDefinition> result = (Map<String, RuleDataSourceDefinition>) invoke("buildRuleDataSourceDefinitionMap", builder, new Class<?>[]{RuleGroupDefinition.class}, ruleGroupDefinition);
            Assertions.assertEquals(1, result.size());
            Assertions.assertEquals("ds_sys_param_list", result.get("ds_sys_param_list").getId());
            Assertions.assertEquals("系统参数", result.get("ds_sys_param_list").getName());
            Assertions.assertSame(RuleDataSourceDefinition.Type.current, result.get("ds_sys_param_list").getType());
            Assertions.assertSame(config1, result.get("ds_sys_param_list").getConfig());
            Assertions.assertEquals(true, result.get("ds_sys_param_list").isEnabled());
            Assertions.assertSame(RuleDataSourceDefinition.Scope.global, result.get("ds_sys_param_list").getScope());
        }
        {
            Map<String, Object> map1 = new HashMap<>();
            map1.put("id", "ds_sys_param_list");
            map1.put("name", "系统参数");
            map1.put("type", "current");
            Map<String, String> config1 = new HashMap<>();
            map1.put("config", config1);
            map1.put("enabled", true);
            map1.put("scope", "global");

            List<Map<String, Object>> list = new ArrayList<>();
            list.add(map1);
            list.add(map1);
            RuleGroupDefinition ruleGroupDefinition = new RuleGroupDefinition();
            Mockito.doReturn(list).when(builder).doBuildRuleDataSourceDefinitions(ruleGroupDefinition);

            RuntimeException exception = Assertions.assertThrows(RuntimeException.class, () -> invoke("buildRuleDataSourceDefinitionMap", builder, new Class<?>[]{RuleGroupDefinition.class}, ruleGroupDefinition));
            Assertions.assertInstanceOf(IllegalArgumentException.class, exception.getCause());
        }
    }

    @Test
    @DisplayName("getFileContent(String)")
    void test05() throws Throwable {
        MockedStatic<FileUtil> mockedStatic = Mockito.mockStatic(FileUtil.class);
        mockedStatic.when(() -> FileUtil.getFileContent("/xxx/yyy", false)).thenReturn("FILEPATH");
        mockedStatic.when(() -> FileUtil.getFileContent("META-INF", true)).thenReturn("CLASSPATH");

        Assertions.assertEquals("FILEPATH", invoke("getFileContent", builder, new Class<?>[]{String.class}, "file:/xxx/yyy"));
        Assertions.assertEquals("CLASSPATH", invoke("getFileContent", builder, new Class<?>[]{String.class}, "classpath:META-INF"));
        Assertions.assertEquals("CLASSPATH", invoke("getFileContent", builder, new Class<?>[]{String.class}, "META-INF"));
        mockedStatic.close();
    }

    @Test
    @DisplayName("doBuildRuleUnitDefinition(Map<String, Object)")
    void test06() throws Throwable {
        Map<String, Object> map = new HashMap<>();
        {
            IllegalArgumentException exception = Assertions.assertThrows(IllegalArgumentException.class, () -> invoke("doBuildRuleUnitDefinition", builder, new Class<?>[]{Map.class}, map));
            Assertions.assertEquals("No such key: expression", exception.getMessage());
        }
        {
            map.put("expression", "EXPRESSION");
            RuleUnitDefinition result = (RuleUnitDefinition) invoke("doBuildRuleUnitDefinition", builder, new Class<?>[]{Map.class}, map);
            Assertions.assertEquals(true, result.isEnabled());
            Assertions.assertSame(RuleDataSourceDefinition.DEFAULT_INSTANCE, result.getDataSourceRef());
            Assertions.assertEquals("EXPRESSION", result.getExpression());
        }
        {
            map.put("enabled", true);
            RuleUnitDefinition result = (RuleUnitDefinition) invoke("doBuildRuleUnitDefinition", builder, new Class<?>[]{Map.class}, map);
            Assertions.assertEquals(true, result.isEnabled());
        }
        {
            map.put("enabled", false);
            RuleUnitDefinition result = (RuleUnitDefinition) invoke("doBuildRuleUnitDefinition", builder, new Class<?>[]{Map.class}, map);
            Assertions.assertEquals(false, result.isEnabled());
        }
        {
            Map<String, RuleDataSourceDefinition> mapping = new HashMap<>();
            RuleDataSourceDefinition ruleDataSourceDefinition = new RuleDataSourceDefinition();
            mapping.put("ds_medicine_list", ruleDataSourceDefinition);
            ReflectionMemberAccessor accessor = new ReflectionMemberAccessor();
            accessor.set(AbstractRuleDefinitionBuilder.class.getDeclaredField("mapping"), builder, mapping);

            map.put("dataSource", "ds_sys_param_list");
            IllegalArgumentException exception = Assertions.assertThrows(IllegalArgumentException.class, () -> invoke("doBuildRuleUnitDefinition", builder, new Class<?>[]{Map.class}, map));
            Assertions.assertEquals("DataSource 'ds_sys_param_list' not found", exception.getMessage());

            map.put("dataSource", "ds_medicine_list");
            RuleUnitDefinition result = (RuleUnitDefinition) invoke("doBuildRuleUnitDefinition", builder, new Class<?>[]{Map.class}, map);
            Assertions.assertSame(ruleDataSourceDefinition, result.getDataSourceRef());
        }
        {
            map.put("path", "file:/xxx/yyy");
            MockedStatic<FileUtil> mockedStatic = Mockito.mockStatic(FileUtil.class);
            mockedStatic.when(() -> FileUtil.getFileContent("/xxx/yyy", false)).thenReturn("FILEPATH");

            RuleUnitDefinition result = (RuleUnitDefinition) invoke("doBuildRuleUnitDefinition", builder, new Class<?>[]{Map.class}, map);
            Assertions.assertEquals("FILEPATH", result.getExpression());
            mockedStatic.close();
        }
    }

    @Test
    @DisplayName("buildRuleUnitDefinition(Map<String, Object)")
    void test07() throws Throwable {
        List<Map<String, Object>> list = new ArrayList<>();
        Map<String, Object> map1 = new HashMap<>();
        map1.put("expression", "EXPRESSION1");
        map1.put("enabled", false);
        list.add(map1);

        Mockito.doReturn(Collections.EMPTY_LIST, list).when(builder).doBuildRuleUnitDefinitions(Mockito.anyMap());
        IllegalArgumentException exception1 = Assertions.assertThrows(IllegalArgumentException.class, () -> invoke("buildRuleUnitDefinition", builder, new Class<?>[]{Map.class}, Collections.EMPTY_MAP));
        Assertions.assertEquals("must contain at least one rule unit", exception1.getMessage());
        IllegalArgumentException exception2 = Assertions.assertThrows(IllegalArgumentException.class, () -> invoke("buildRuleUnitDefinition", builder, new Class<?>[]{Map.class}, Collections.EMPTY_MAP));
        Assertions.assertEquals("must contain at least one enabled rule unit", exception2.getMessage());

        Map<String, Object> map2 = new HashMap<>();
        map2.put("expression", "EXPRESSION2");
        map2.put("enabled", true);
        Map<String, Object> map3 = new HashMap<>();
        map3.put("expression", "EXPRESSION3");
        map3.put("enabled", true);
        list.add(map2);
        list.add(map3);

        RuleUnitDefinition result1 = (RuleUnitDefinition) invoke("buildRuleUnitDefinition", builder, new Class<?>[]{Map.class}, Collections.EMPTY_MAP);
        Assertions.assertEquals(2, result1.getIndex());
        Assertions.assertEquals(true, result1.isEnabled());
        Assertions.assertSame(RuleDataSourceDefinition.DEFAULT_INSTANCE, result1.getDataSourceRef());
        Assertions.assertEquals("EXPRESSION2", result1.getExpression());

        RuleUnitDefinition result2 = result1.getNext();
        Assertions.assertEquals(3, result2.getIndex());
        Assertions.assertEquals(true, result2.isEnabled());
        Assertions.assertSame(RuleDataSourceDefinition.DEFAULT_INSTANCE, result2.getDataSourceRef());
        Assertions.assertEquals("EXPRESSION3", result2.getExpression());

        Assertions.assertNull(result2.getNext());
    }

    @Test
    @DisplayName("buildRuleListDefinition(RuleGroupDefinition)")
    void test08() throws Throwable {
        RuleGroupDefinition definition = new RuleGroupDefinition();
        Map<String, Object> map = new HashMap<>();
        Mockito.doReturn(Collections.EMPTY_MAP, map).when(builder).doBuildRuleListDefinition(definition);

        {
            Assertions.assertNull(invoke("buildRuleListDefinition", builder, new Class<?>[]{RuleGroupDefinition.class}, definition));
        }
        {
            map.put("id", "1");
            RuntimeException exception = Assertions.assertThrows(RuntimeException.class, () -> invoke("buildRuleListDefinition", builder, new Class<?>[]{RuleGroupDefinition.class}, definition));
            Assertions.assertEquals("No such key: name", exception.getCause().getMessage());
        }
        {
            map.put("name", "黑名单");
            RuntimeException exception = Assertions.assertThrows(RuntimeException.class, () -> invoke("buildRuleListDefinition", builder, new Class<?>[]{RuleGroupDefinition.class}, definition));
            Assertions.assertEquals("No such key: type", exception.getCause().getMessage());
        }
        {
            List<Map<String, Object>> list = new ArrayList<>();
            Map<String, Object> map1 = new HashMap<>();
            map1.put("expression", "EXPRESSION1");
            map1.put("enabled", true);
            list.add(map1);
            Mockito.doReturn(list).when(builder).doBuildRuleUnitDefinitions(map);

            map.put("type", "blackList");
            RuleListDefinition result = (RuleListDefinition) invoke("buildRuleListDefinition", builder, new Class<?>[]{RuleGroupDefinition.class}, definition);
            Assertions.assertEquals("1", result.getId());
            Assertions.assertTrue(result.isEnabled());
            Assertions.assertEquals("黑名单", result.getName());
            Assertions.assertSame(RuleListDefinition.Type.blackList, result.getType());

            RuleUnitDefinition ruleUnitDefinition = result.getRuleUnitDefinition();
            Assertions.assertEquals(1, ruleUnitDefinition.getIndex());
            Assertions.assertEquals(true, ruleUnitDefinition.isEnabled());
            Assertions.assertSame(RuleDataSourceDefinition.DEFAULT_INSTANCE, ruleUnitDefinition.getDataSourceRef());
            Assertions.assertEquals("EXPRESSION1", ruleUnitDefinition.getExpression());
        }
        {
            map.put("id", null);
            RuleListDefinition result = (RuleListDefinition) invoke("buildRuleListDefinition", builder, new Class<?>[]{RuleGroupDefinition.class}, definition);
            Assertions.assertNull(result.getId());
        }
        {
            map.put("enabled", true);
            RuleListDefinition result = (RuleListDefinition) invoke("buildRuleListDefinition", builder, new Class<?>[]{RuleGroupDefinition.class}, definition);
            Assertions.assertTrue(result.isEnabled());
        }
        {
            map.put("enabled", false);
            RuleListDefinition result = (RuleListDefinition) invoke("buildRuleListDefinition", builder, new Class<?>[]{RuleGroupDefinition.class}, definition);
            Assertions.assertFalse(result.isEnabled());
        }
    }

    @Test
    @DisplayName("buildRuleDefinition(Map<String, Object>)")
    void test09() throws Throwable {
        Map<String, Object> map = new HashMap<>();
        {
            RuntimeException exception = Assertions.assertThrows(RuntimeException.class, () -> invoke("buildRuleDefinition", builder, new Class<?>[]{Map.class}, map));
            Assertions.assertEquals("No such key: id", exception.getCause().getMessage());
        }
        {
            map.put("id", "1");
            RuntimeException exception = Assertions.assertThrows(RuntimeException.class, () -> invoke("buildRuleDefinition", builder, new Class<?>[]{Map.class}, map));
            Assertions.assertEquals("No such key: desc", exception.getCause().getMessage());
        }
        {
            map.put("desc", "testing....");
            RuntimeException exception = Assertions.assertThrows(RuntimeException.class, () -> invoke("buildRuleDefinition", builder, new Class<?>[]{Map.class}, map));
            Assertions.assertEquals("No such key: name", exception.getCause().getMessage());
        }
        {
            map.put("name", "风险账户10星");
            Map<String, Object> extended = new HashMap<>();
            Mockito.doReturn(extended).when(builder).buildRuleExtendedProperties(map);

            List<Map<String, Object>> list = new ArrayList<>();
            Map<String, Object> map1 = new HashMap<>();
            map1.put("expression", "EXPRESSION1");
            map1.put("enabled", true);
            list.add(map1);
            Mockito.doReturn(list).when(builder).doBuildRuleUnitDefinitions(map);

            RuleDefinition result = (RuleDefinition) invoke("buildRuleDefinition", builder, new Class<?>[]{Map.class}, map);
            Assertions.assertEquals("1", result.getId());
            Assertions.assertTrue(result.isEnabled());
            Assertions.assertEquals("testing....", result.getDesc());
            Assertions.assertEquals("风险账户10星", result.getName());
            Assertions.assertEquals(0, result.getPriority());
            Assertions.assertEquals(0, result.getScore());
            Assertions.assertSame(extended, result.getExtended());

            RuleUnitDefinition ruleUnitDefinition = result.getRuleUnitDefinition();
            Assertions.assertEquals(1, ruleUnitDefinition.getIndex());
            Assertions.assertEquals(true, ruleUnitDefinition.isEnabled());
            Assertions.assertSame(RuleDataSourceDefinition.DEFAULT_INSTANCE, ruleUnitDefinition.getDataSourceRef());
            Assertions.assertEquals("EXPRESSION1", ruleUnitDefinition.getExpression());
        }
    }

    @Test
    @DisplayName("buildRuleDefinitions(RuleGroupDefinition)")
    void test10() throws Throwable {
        Map<String, Object> map1 = new HashMap<>();
        map1.put("id", "1");
        map1.put("desc", "testing1");
        map1.put("name", "风险账户10星");
        map1.put("enabled", true);
        map1.put("priority", 1);
        Map<String, Object> extended1 = new HashMap<>();
        Mockito.doReturn(extended1).when(builder).buildRuleExtendedProperties(map1);

        List<Map<String, Object>> unitList1 = new ArrayList<>();
        Map<String, Object> unitMap1 = new HashMap<>();
        unitMap1.put("expression", "EXPRESSION1");
        unitMap1.put("enabled", true);
        unitList1.add(unitMap1);
        Mockito.doReturn(unitList1).when(builder).doBuildRuleUnitDefinitions(map1);

        //=======================================

        Map<String, Object> map2 = new HashMap<>();
        map2.put("id", "2");
        map2.put("desc", "testing2");
        map2.put("name", "风险账户9星");
        map2.put("enabled", true);
        map2.put("priority", 2);
        Map<String, Object> extended2 = new HashMap<>();
        Mockito.doReturn(extended2).when(builder).buildRuleExtendedProperties(map2);

        List<Map<String, Object>> unitList2 = new ArrayList<>();
        Map<String, Object> unitMap2 = new HashMap<>();
        unitMap2.put("expression", "EXPRESSION2");
        unitMap2.put("enabled", true);
        unitList2.add(unitMap2);
        Mockito.doReturn(unitList2).when(builder).doBuildRuleUnitDefinitions(map2);

        //=======================================

        Map<String, Object> map3 = new HashMap<>();
        map3.put("id", "3");
        map3.put("desc", "testing3");
        map3.put("name", "风险账户8星");
        map3.put("enabled", false);
        map3.put("priority", 3);
        Map<String, Object> extended3 = new HashMap<>();
        Mockito.doReturn(extended3).when(builder).buildRuleExtendedProperties(map3);

        List<Map<String, Object>> unitList3 = new ArrayList<>();
        Map<String, Object> unitMap3 = new HashMap<>();
        unitMap3.put("expression", "EXPRESSION3");
        unitMap3.put("enabled", true);
        unitList3.add(unitMap3);
        Mockito.doReturn(unitList3).when(builder).doBuildRuleUnitDefinitions(map3);

        List<Map<String, Object>> list1 = new ArrayList<>();
        list1.add(map1);
        list1.add(map2);
        list1.add(map3);

        List<Map<String, Object>> list2 = new ArrayList<>();
        list2.add(map1);
        list2.add(map1);

        RuleGroupDefinition ruleGroupDefinition = new RuleGroupDefinition();
        Mockito.doReturn(Collections.EMPTY_LIST, list1, list2).when(builder).doBuildRuleDefinitions(ruleGroupDefinition);

        {
            RuntimeException exception = Assertions.assertThrows(RuntimeException.class, () -> invoke("buildRuleDefinitions", builder, new Class<?>[]{RuleGroupDefinition.class}, ruleGroupDefinition));
            Assertions.assertEquals("must contain at least one rule", exception.getCause().getMessage());
        }
        {
            List<RuleDefinition> result = (List<RuleDefinition>) invoke("buildRuleDefinitions", builder, new Class<?>[]{RuleGroupDefinition.class}, ruleGroupDefinition);
            Assertions.assertEquals(2, result.size());

            Assertions.assertEquals("1", result.get(0).getId());
            Assertions.assertEquals("2", result.get(1).getId());
        }
        {
            RuntimeException exception = Assertions.assertThrows(RuntimeException.class, () -> invoke("buildRuleDefinitions", builder, new Class<?>[]{RuleGroupDefinition.class}, ruleGroupDefinition));
            Assertions.assertInstanceOf(IllegalArgumentException.class, exception.getCause());
        }
    }

    @Test
    @DisplayName("buildRuleParamDefinition(Map<String, Object>)")
    void test11() throws Throwable {
        Map<String, Object> map = new HashMap<>();
        {
            IllegalArgumentException exception = Assertions.assertThrows(IllegalArgumentException.class, () -> invoke("buildRuleParamDefinition", builder, new Class<?>[]{Map.class}, map));
            Assertions.assertEquals("No such key: id", exception.getMessage());
        }
        {
            map.put("id", "v_card_length");
            IllegalArgumentException exception = Assertions.assertThrows(IllegalArgumentException.class, () -> invoke("buildRuleParamDefinition", builder, new Class<?>[]{Map.class}, map));
            Assertions.assertEquals("No such key: name", exception.getMessage());
        }
        {
            map.put("name", "卡号长度");
            IllegalArgumentException exception = Assertions.assertThrows(IllegalArgumentException.class, () -> invoke("buildRuleParamDefinition", builder, new Class<?>[]{Map.class}, map));
            Assertions.assertEquals("No such key: expression", exception.getMessage());
        }
        {
            map.put("expression", "v_card == nil ? nil : string.length(v_card)");
            RuleParamDefinition result = (RuleParamDefinition) invoke("buildRuleParamDefinition", builder, new Class<?>[]{Map.class}, map);
            Assertions.assertEquals("v_card_length", result.getId());
            Assertions.assertEquals("卡号长度", result.getName());
            Assertions.assertTrue(result.isEnabled());
            Assertions.assertEquals("v_card == nil ? nil : string.length(v_card)", result.getExpression());
        }
        {
            map.put("enabled", true);
            RuleParamDefinition result = (RuleParamDefinition) invoke("buildRuleParamDefinition", builder, new Class<?>[]{Map.class}, map);
            Assertions.assertTrue(result.isEnabled());
        }
        {
            map.put("enabled", false);
            RuleParamDefinition result = (RuleParamDefinition) invoke("buildRuleParamDefinition", builder, new Class<?>[]{Map.class}, map);
            Assertions.assertFalse(result.isEnabled());
        }
        {
            map.put("path", "file:/xxx/yyy");
            MockedStatic<FileUtil> mockedStatic = Mockito.mockStatic(FileUtil.class);
            mockedStatic.when(() -> FileUtil.getFileContent("/xxx/yyy", false)).thenReturn("FILEPATH");

            RuleParamDefinition result = (RuleParamDefinition) invoke("buildRuleParamDefinition", builder, new Class<?>[]{Map.class}, map);
            Assertions.assertEquals("FILEPATH", result.getExpression());
            mockedStatic.close();
        }
    }

    @Test
    @DisplayName("buildRuleParamDefinitions(RuleGroupDefinition)")
    void test12() throws Throwable {
        Map<String, Object> map1 = new HashMap<>();
        map1.put("id", "v_card_length");
        map1.put("name", "卡号长度");
        map1.put("expression", "v_card == nil ? nil : string.length(v_card)");
        map1.put("enabled", true);

        Map<String, Object> map2 = new HashMap<>();
        map2.put("id", "v_phone_belong");
        map2.put("name", "手机归属");
        map2.put("expression", "string.substring(v_phone, 0, 3)");
        map2.put("enabled", false);

        List<Map<String, Object>> list = new ArrayList<>();
        list.add(map1);
        list.add(map2);
        RuleGroupDefinition ruleGroupDefinition = new RuleGroupDefinition();
        Mockito.doThrow(IllegalArgumentException.class).doReturn(list).when(builder).doBuildRuleParamDefinitions(ruleGroupDefinition);

        {
            RuntimeException exception = Assertions.assertThrows(RuntimeException.class, () -> invoke("buildRuleParamDefinitions", builder, new Class<?>[]{RuleGroupDefinition.class}, ruleGroupDefinition));
            Assertions.assertInstanceOf(IllegalArgumentException.class, exception.getCause());
        }
        {
            List<RuleParamDefinition> result = (List<RuleParamDefinition>) invoke("buildRuleParamDefinitions", builder, new Class<?>[]{RuleGroupDefinition.class}, ruleGroupDefinition);
            Assertions.assertEquals(1, result.size());
            Assertions.assertEquals("v_card_length", result.get(0).getId());
            Assertions.assertEquals("卡号长度", result.get(0).getName());
            Assertions.assertTrue(result.get(0).isEnabled());
            Assertions.assertEquals("v_card == nil ? nil : string.length(v_card)", result.get(0).getExpression());
        }
    }

    @Test
    @DisplayName("fallback()")
    void test13() {
        RuleGroupDefinitionContext context = Mockito.mock(RuleGroupDefinitionContext.class);
        try (MockedStatic<RuleGroupDefinitionContext> mocked = Mockito.mockStatic(RuleGroupDefinitionContext.class)) {
            mocked.when(RuleGroupDefinitionContext::getInstance).thenReturn(context);
            builder.fallback();
            Mockito.verify(context).toggle();
        }
    }

    private Object invoke(String methodName, Object target, Class<?>[] classes, Object arg) throws Throwable {
        ReflectionMemberAccessor accessor = new ReflectionMemberAccessor();
        Method method = AbstractRuleDefinitionBuilder.class.getDeclaredMethod(methodName, classes);
        try {
            return accessor.invoke(method, target, arg);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

}
