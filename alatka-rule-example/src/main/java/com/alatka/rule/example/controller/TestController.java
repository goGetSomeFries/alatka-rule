package com.alatka.rule.example.controller;

import com.alatka.common.admin.model.ResMessage;
import com.alatka.rule.core.RuleEngine;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Tag(name = "规则")
@RestController
@RequestMapping("/")
public class TestController {

    private RuleEngine ruleEngine;

    @Operation(summary = "执行规则")
    @PostMapping("/rule/execute")
    public ResMessage<Void> execute(@Valid @RequestBody Map<String, Object> params) {
        return ResMessage.success(() -> ruleEngine.execute("med", params));
    }

    @Autowired
    public void setRuleEngine(RuleEngine ruleEngine) {
        this.ruleEngine = ruleEngine;
    }
}
