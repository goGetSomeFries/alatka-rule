package com.alatka.rule.core.definition;

import com.alatka.rule.core.context.RuleGroupDefinition;
import com.alatka.rule.core.support.FileWrapper;
import com.alatka.rule.core.util.YamlUtil;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Yaml文件规则构建器
 *
 * @author whocares
 */
public class YamlRuleDefinitionBuilder extends FileRuleDefinitionBuilder {

    private static final String YAML_ROOT_NAME = "alatka.rule";

    public YamlRuleDefinitionBuilder() {
    }

    public YamlRuleDefinitionBuilder(String pathExpression) {
        super(pathExpression);
    }

    @Override
    protected Map<String, Object> initRootModel(FileWrapper source) {
        return YamlUtil.getMap(source, YAML_ROOT_NAME, Object.class);
    }

    @Override
    @SuppressWarnings("unchecked")
    protected List<Map<String, Object>> doBuildRuleDataSourceDefinitions(RuleGroupDefinition ruleGroupDefinition) {
        return this.getValueWithMap(this.rootModel, "dataSource", Collections.EMPTY_LIST);
    }

    @Override
    @SuppressWarnings("unchecked")
    protected List<Map<String, Object>> doBuildRuleParamDefinitions(RuleGroupDefinition ruleGroupDefinition) {
        return this.getValueWithMap(this.rootModel, "params", Collections.EMPTY_LIST);
    }

    @Override
    @SuppressWarnings("unchecked")
    protected Map<String, Object> doBuildRuleListDefinition(RuleGroupDefinition ruleGroupDefinition) {
        return this.getValueWithMap(this.rootModel, "filterList", Collections.EMPTY_MAP);
    }

    @Override
    @SuppressWarnings("unchecked")
    protected List<Map<String, Object>> doBuildRuleDefinitions(RuleGroupDefinition ruleGroupDefinition) {
        return this.getValueWithMap(this.rootModel, "ruleSet", Collections.EMPTY_LIST);
    }

    @Override
    @SuppressWarnings("unchecked")
    protected Map<String, Object> buildRuleExtendedProperties(Map<String, Object> map) {
        return this.getValueWithMap(map, "extended", Collections.EMPTY_MAP);
    }

    @Override
    @SuppressWarnings("unchecked")
    protected List<Map<String, Object>> doBuildRuleUnitDefinitions(Map<String, Object> map) {
        return this.getValueWithMap(map, "units", Collections.EMPTY_LIST);
    }

    @Override
    protected String[] suffix() {
        return new String[]{".yaml", ".yml"};
    }

}
