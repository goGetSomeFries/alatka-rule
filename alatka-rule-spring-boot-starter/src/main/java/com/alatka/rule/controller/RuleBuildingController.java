package com.alatka.rule.controller;

import com.alatka.common.admin.model.ResMessage;
import com.alatka.rule.core.definition.RuleDefinitionBuilder;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "规则构建")
@RestController
@RequestMapping("/rule")
public class RuleBuildingController {

    private RuleDefinitionBuilder ruleDefinitionBuilder;

    @Operation(summary = "部署")
    @PostMapping("/deploy")
    public ResMessage<Void> deploy(@Valid @RequestBody List<String> groups) {
        return ResMessage.success(() -> ruleDefinitionBuilder.refresh(groups.toArray(new String[0])));
    }

    @Operation(summary = "回退")
    @PostMapping("/fallback")
    public ResMessage<Void> fallback() {
        return ResMessage.success(() -> ruleDefinitionBuilder.fallback());
    }

    @Autowired
    public void setRuleDefinitionBuilder(RuleDefinitionBuilder ruleDefinitionBuilder) {
        this.ruleDefinitionBuilder = ruleDefinitionBuilder;
    }
}
