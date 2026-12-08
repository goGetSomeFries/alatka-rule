package com.alatka.rule.core.context;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class RuleGroupDefinitionContextTest {

    @Test
    @DisplayName("单例")
    void test01() {
        RuleGroupDefinitionContext context1 = RuleGroupDefinitionContext.getInstance();
        RuleGroupDefinitionContext context2 = RuleGroupDefinitionContext.getInstance();
        RuleGroupDefinitionContext context3 = RuleGroupDefinitionContext.getInstance();

        Assertions.assertSame(context1, context2);
        Assertions.assertSame(context1, context3);
    }

    @Test
    void test02() {
        RuleGroupDefinitionContext context = RuleGroupDefinitionContext.getInstance();
        RuleGroupDefinitionSnapshot snapshotV1 = new RuleGroupDefinitionSnapshot();
        context.setSnapshot(snapshotV1);
        Assertions.assertSame(snapshotV1, context.getSnapshot());

        RuleGroupDefinitionSnapshot snapshotV2 = new RuleGroupDefinitionSnapshot();
        context.setSnapshot(snapshotV2);
        Assertions.assertSame(snapshotV2, context.getSnapshot());

        context.toggle();
        Assertions.assertSame(snapshotV1, context.getSnapshot());
    }

    @Disabled
    @Test
    @DisplayName("并发")
    void test03() {
        // TODO
    }

}
