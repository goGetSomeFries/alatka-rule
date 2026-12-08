package com.alatka.rule.core.context;

import com.alatka.rule.core.support.aviator.function.ExitFunction;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.AviatorEvaluatorInstance;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 规则组 Snapshot，维护{@link RuleGroupDefinition} -> {@link RuleDefinition}/{@link RuleParamDefinition}集合
 *
 * @author whocares
 */
public final class RuleGroupDefinitionSnapshot {

    private final Map<RuleGroupDefinition, List<RuleDefinition>> ruleDefinitionsMap = new HashMap<>();

    private final Map<RuleGroupDefinition, List<RuleParamDefinition>> ruleParamDefinitionsMap = new HashMap<>();

    private final ConcurrentHashMap<RuleGroupDefinition, ConcurrentHashMap<String, Object>> globalScopeDataMap = new ConcurrentHashMap<>();

    private final AviatorEvaluatorInstance aviatorEvaluatorInstance;

    public RuleGroupDefinitionSnapshot() {
        AviatorEvaluatorInstance instance = AviatorEvaluator.newInstance();
        instance.addFunction(new ExitFunction());
        this.aviatorEvaluatorInstance = instance;
    }

    public AviatorEvaluatorInstance getAviatorEvaluatorInstance() {
        return this.aviatorEvaluatorInstance;
    }

    public RuleGroupDefinition getRuleGroupDefinition(String ruleGroupName) {
        RuleGroupDefinition ruleGroupDefinition = new RuleGroupDefinition(ruleGroupName);
        return this.ruleDefinitionsMap.keySet()
                .stream()
                .filter(ruleGroupDefinition::equals)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(ruleGroupName + " not exists"));
    }

    /**
     * 根据规则组名称获取规则集合
     *
     * @param ruleGroupName 规则组名称
     * @return 规则集合
     */
    public List<RuleDefinition> getRuleDefinitions(String ruleGroupName) {
        RuleGroupDefinition ruleGroupDefinition = new RuleGroupDefinition(ruleGroupName);
        List<RuleDefinition> ruleDefinitions = this.ruleDefinitionsMap.get(ruleGroupDefinition);
        if (ruleDefinitions == null) {
            throw new IllegalArgumentException(ruleGroupName + " not exists");
        }
        return ruleDefinitions;
    }

    /**
     * 根据规则组名称获取规则入参处理集合
     *
     * @param ruleGroupName 规则组名称
     * @return 规则入参处理集合
     */
    public List<RuleParamDefinition> getRuleParamDefinitions(String ruleGroupName) {
        RuleGroupDefinition ruleGroupDefinition = new RuleGroupDefinition(ruleGroupName);
        List<RuleParamDefinition> ruleParamDefinitions = this.ruleParamDefinitionsMap.get(ruleGroupDefinition);
        if (ruleParamDefinitions == null) {
            throw new IllegalArgumentException(ruleGroupName + " not exists");
        }
        return ruleParamDefinitions;
    }

    public ConcurrentHashMap<String, Object> getGlobalScopeData(String ruleGroupName) {
        RuleGroupDefinition ruleGroupDefinition = new RuleGroupDefinition(ruleGroupName);
        return this.globalScopeDataMap.computeIfAbsent(ruleGroupDefinition, key -> new ConcurrentHashMap<>());
    }

    /**
     * 初始化规则组和规则集合映射
     *
     * @param ruleGroupDefinition 规则组
     * @param ruleDefinitions     规则集合
     */
    public void initRuleDefinitions(RuleGroupDefinition ruleGroupDefinition, List<RuleDefinition> ruleDefinitions) {
        if (this.ruleDefinitionsMap.containsKey(ruleGroupDefinition)) {
            throw new IllegalArgumentException(ruleGroupDefinition + " already exists");
        }
        this.ruleDefinitionsMap.put(ruleGroupDefinition, ruleDefinitions);
    }

    /**
     * 初始化规则组和规则入参处理集合映射
     *
     * @param ruleGroupDefinition  规则组
     * @param ruleParamDefinitions 规则入参处理集合
     */
    public void initRuleParamDefinitions(RuleGroupDefinition ruleGroupDefinition, List<RuleParamDefinition> ruleParamDefinitions) {
        if (ruleParamDefinitionsMap.containsKey(ruleGroupDefinition)) {
            throw new IllegalArgumentException(ruleGroupDefinition + " already exists");
        }
        this.ruleParamDefinitionsMap.put(ruleGroupDefinition, ruleParamDefinitions);
    }
}
