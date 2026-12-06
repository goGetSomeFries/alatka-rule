package com.alatka.rule.core.context;

import java.util.concurrent.atomic.AtomicReference;

/**
 * {@link RuleGroupDefinitionSnapshot} Context
 *
 * @author whocares
 */
public class RuleGroupDefinitionContext {

    private final AtomicReference<SnapshotHolder> holderRef = new AtomicReference<>(new SnapshotHolder(null, null));

    private RuleGroupDefinitionContext() {
    }

    public void setSnapshot(RuleGroupDefinitionSnapshot snapshot) {
        holderRef.updateAndGet(old -> new SnapshotHolder(snapshot, old.current));
    }

    public RuleGroupDefinitionSnapshot getSnapshot() {
        return holderRef.get().current;
    }

    public void toggle() {
        holderRef.updateAndGet(old -> {
            if (old.previous == null) {
                throw new IllegalStateException("不存在可回退的规则版本");
            }
            return new SnapshotHolder(old.previous, old.current);
        });
    }

    private class SnapshotHolder {

        private final RuleGroupDefinitionSnapshot current;
        private final RuleGroupDefinitionSnapshot previous;

        private SnapshotHolder(RuleGroupDefinitionSnapshot current, RuleGroupDefinitionSnapshot previous) {
            this.current = current;
            this.previous = previous;
        }
    }

    public static RuleGroupDefinitionContext getInstance() {
        return Inner.INSTANCE;
    }

    private static class Inner {
        private static final RuleGroupDefinitionContext INSTANCE = new RuleGroupDefinitionContext();
    }
}
