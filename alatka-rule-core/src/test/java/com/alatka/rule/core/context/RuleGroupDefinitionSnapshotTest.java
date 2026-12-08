package com.alatka.rule.core.context;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.internal.util.reflection.ReflectionMemberAccessor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class RuleGroupDefinitionSnapshotTest {

    @Test
    @DisplayName("getAviatorEvaluatorInstance()")
    void test04() {
        RuleGroupDefinitionSnapshot snapshotV1 = new RuleGroupDefinitionSnapshot();
        Assertions.assertNotNull(snapshotV1.getAviatorEvaluatorInstance());
        RuleGroupDefinitionSnapshot snapshotV2 = new RuleGroupDefinitionSnapshot();
        Assertions.assertNotSame(snapshotV1, snapshotV2);
    }

    @Test
    @DisplayName("initRuleDefinitions()/getRuleDefinitions()/getRuleGroupDefinition()")
    void test05() {
        RuleGroupDefinitionSnapshot snapshot = new RuleGroupDefinitionSnapshot();
        List<RuleDefinition> list = new ArrayList<>(0);
        RuleGroupDefinition ruleGroupDefinition = new RuleGroupDefinition("1");
        snapshot.initRuleDefinitions(ruleGroupDefinition, list);
        Assertions.assertThrows(IllegalArgumentException.class, () -> snapshot.initRuleDefinitions(new RuleGroupDefinition("1"), Collections.EMPTY_LIST), new RuleGroupDefinition("1") + " already exists");

        Assertions.assertSame(list, snapshot.getRuleDefinitions("1"));
        Assertions.assertThrows(IllegalArgumentException.class, () -> snapshot.getRuleDefinitions("2"), "2 not exists");

        Assertions.assertSame(ruleGroupDefinition, snapshot.getRuleGroupDefinition("1"));
        Assertions.assertThrows(IllegalArgumentException.class, () -> snapshot.getRuleDefinitions("2"), "2 not exists");
    }

    @Test
    @DisplayName("initRuleParamDefinitions()/getRuleParamDefinitions()")
    void test06() {
        RuleGroupDefinitionSnapshot snapshot = new RuleGroupDefinitionSnapshot();
        List<RuleParamDefinition> list = new ArrayList<>(0);
        snapshot.initRuleParamDefinitions(new RuleGroupDefinition("1"), list);
        Assertions.assertThrows(IllegalArgumentException.class, () -> snapshot.initRuleParamDefinitions(new RuleGroupDefinition("1"), Collections.EMPTY_LIST), new RuleGroupDefinition("1") + " already exists");

        Assertions.assertSame(list, snapshot.getRuleParamDefinitions("1"));
        Assertions.assertThrows(IllegalArgumentException.class, () -> snapshot.getRuleParamDefinitions("2"), "2 not exists");

    }

    @Test
    @DisplayName("getGlobalScopeData()")
    void test07() throws NoSuchFieldException, IllegalAccessException {
        RuleGroupDefinitionSnapshot snapshot = new RuleGroupDefinitionSnapshot();
        ReflectionMemberAccessor reflectionMemberAccessor = new ReflectionMemberAccessor();
        Map<String, Object> map1 = (Map<String, Object>) reflectionMemberAccessor.get(RuleGroupDefinitionSnapshot.class.getDeclaredField("globalScopeDataMap"), snapshot);
        Assertions.assertEquals(0, map1.size());

        snapshot.getGlobalScopeData("3");

        Map<String, Object> map2 = (Map<String, Object>) reflectionMemberAccessor.get(RuleGroupDefinitionSnapshot.class.getDeclaredField("globalScopeDataMap"), snapshot);
        Assertions.assertEquals(1, map2.size());
    }

}
