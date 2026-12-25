package com.alatka.rule;

import com.fasterxml.jackson.annotation.JsonAlias;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "alatka.rule")
public class AlatkaRuleProperties {

    private boolean enabled;

    private Type type;

    @JsonAlias({"classpath"})
    private String pathExpression;

    private String[] groups = new String[0];

    public enum Type {
        yaml, xml, database
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public String getPathExpression() {
        return pathExpression;
    }

    public void setPathExpression(String pathExpression) {
        this.pathExpression = pathExpression;
    }

    public String[] getGroups() {
        return groups;
    }

    public void setGroups(String[] groups) {
        this.groups = groups;
    }
}
