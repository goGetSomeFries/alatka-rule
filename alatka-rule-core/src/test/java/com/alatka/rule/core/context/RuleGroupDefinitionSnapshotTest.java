package com.alatka.rule.core.context;

import com.googlecode.aviator.AviatorEvaluatorInstance;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.internal.util.reflection.ReflectionMemberAccessor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class RuleGroupDefinitionSnapshotTest {

    @Test
    @DisplayName("getAviatorEvaluatorInstance()")
    void test04() {
        RuleGroupDefinitionSnapshot snapshotV1 = new RuleGroupDefinitionSnapshot();
        AviatorEvaluatorInstance aviatorEvaluatorInstanceV1 = snapshotV1.getAviatorEvaluatorInstance();
        Assertions.assertNotNull(aviatorEvaluatorInstanceV1);
        Assertions.assertNotNull(aviatorEvaluatorInstanceV1.getFunction("alatka.exit"));

        RuleGroupDefinitionSnapshot snapshotV2 = new RuleGroupDefinitionSnapshot();
        Assertions.assertNotSame(aviatorEvaluatorInstanceV1, snapshotV2.getAviatorEvaluatorInstance());
    }

    @Test
    @DisplayName("initRuleDefinitions()/getRuleDefinitions()/getRuleGroupDefinition()")
    void test05() {
        RuleGroupDefinitionSnapshot snapshot = new RuleGroupDefinitionSnapshot();
        List<RuleDefinition> list = new ArrayList<>(0);
        RuleGroupDefinition ruleGroupDefinition = new RuleGroupDefinition("1");
        snapshot.initRuleDefinitions(ruleGroupDefinition, list);
        IllegalArgumentException exception1 = Assertions.assertThrows(IllegalArgumentException.class, () -> snapshot.initRuleDefinitions(new RuleGroupDefinition("1"), Collections.EMPTY_LIST));
        Assertions.assertEquals(new RuleGroupDefinition("1") + " already exists", exception1.getMessage());

        Assertions.assertSame(list, snapshot.getRuleDefinitions("1"));
        IllegalArgumentException exception2 = Assertions.assertThrows(IllegalArgumentException.class, () -> snapshot.getRuleDefinitions("2"));
        Assertions.assertEquals("2 not exists", exception2.getMessage());

        Assertions.assertSame(ruleGroupDefinition, snapshot.getRuleGroupDefinition("1"));
        IllegalArgumentException exception3 = Assertions.assertThrows(IllegalArgumentException.class, () -> snapshot.getRuleGroupDefinition("2"));
        Assertions.assertEquals("2 not exists", exception3.getMessage());
    }

    @Test
    @DisplayName("initRuleParamDefinitions()/getRuleParamDefinitions()")
    void test06() {
        RuleGroupDefinitionSnapshot snapshot = new RuleGroupDefinitionSnapshot();
        List<RuleParamDefinition> list = new ArrayList<>(0);
        snapshot.initRuleParamDefinitions(new RuleGroupDefinition("1"), list);
        IllegalArgumentException exception1 = Assertions.assertThrows(IllegalArgumentException.class, () -> snapshot.initRuleParamDefinitions(new RuleGroupDefinition("1"), Collections.EMPTY_LIST));
        Assertions.assertEquals(new RuleGroupDefinition("1") + " already exists", exception1.getMessage());

        Assertions.assertSame(list, snapshot.getRuleParamDefinitions("1"));
        IllegalArgumentException exception2 = Assertions.assertThrows(IllegalArgumentException.class, () -> snapshot.getRuleParamDefinitions("2"));
        Assertions.assertEquals("2 not exists", exception2.getMessage());

    }

    @Test
    @DisplayName("getGlobalScopeData()")
    void test07() throws NoSuchFieldException, IllegalAccessException {
        RuleGroupDefinitionSnapshot snapshot = new RuleGroupDefinitionSnapshot();
        ConcurrentHashMap<String, Object> globalScopeDataV1 = snapshot.getGlobalScopeData("1");
        ConcurrentHashMap<String, Object> globalScopeDataV2 = snapshot.getGlobalScopeData("2");
        Assertions.assertNotNull(globalScopeDataV1);
        Assertions.assertNotNull(globalScopeDataV2);
        Assertions.assertNotSame(globalScopeDataV1, globalScopeDataV2);

        ReflectionMemberAccessor reflectionMemberAccessor = new ReflectionMemberAccessor();
        Map<String, Object> globalScopeDataMap = (Map<String, Object>) reflectionMemberAccessor.get(RuleGroupDefinitionSnapshot.class.getDeclaredField("globalScopeDataMap"), snapshot);
        Assertions.assertEquals(2, globalScopeDataMap.size());
    }

}
