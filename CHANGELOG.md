# Changelog

## [v2.24.0 & v2.24.0-jdk17] - 2026-12-23

### Added

- 新增 Github Actions 自动发布功能
- **alatka-rule-admin** 模块增加 favicon.ico

### Changed

- **alatka-rule-admin** 模块公共功能迁移至 **alatka-admin-common** 模块，并引入其 POM 依赖
- Xml / Yaml 规则配置方式支持系统路径（增加`file:`前缀），原有类路径以`classpath:`作为前缀；为兼容旧版本，无前缀默认为类路径
  ```java
  RuleDefinitionBuilder builder = new XmlRuleDefinitionBuilder("file:/xxx/yyy"); // 系统路径
  ```
  ```java
  RuleDefinitionBuilder builder = new YamlRuleDefinitionBuilder("classpath:META-INF/"); // 类路径
  ```
  ```java
  RuleDefinitionBuilder builder = new YamlRuleDefinitionBuilder("META-INF/"); // 默认类路径
  ```
- **alatka-rule-spring-boot-starter** 模块`alatka.rule.classpath`属性调整为`alatka.rule.pathExpression`，用于支持路径前缀功能，
  `alatka.rule.classpath`作为兼容旧版保留，后续可能会被删除
  ```yaml
  alatka.rule:
    pathExpression: classpath:META-INF/ # 类路径
    # pathExpression: file:/xxx/yyy  # 系统路径
    # pathExpression: META-INF/  # 默认类路径
    # classpath: META-INF/  兼容旧版本
  ```
- Xml / Yaml 规则配置方式中 **path** 属性（规则单元 Aviator 表达式文件路径），同样新增支持系统路径（增加`file:`前缀），
  原有类路径以`classpath:`作为前缀；为兼容旧版本，无前缀默认为类路径
  ```xml
  <?xml version="1.0" encoding="UTF-8" ?>
  <root xmlns="http://rule.alatka.com" 
    xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" 
    xsi:schemaLocation="http://rule.alatka.com alatka-rule.xsd">
    <alatka-rule name="欺诈规则组" type="all">
      <ruleSet>
        <!-- file: 前缀，系统路径 -->
        <rule id="1" name="风险账户10星" desc="testing....">
          <unit path="file:/xxx/yyy/test1.av"/>
        </rule>
        <!-- classpath: 前缀，类路径 -->
        <rule id="2" name="风险账户9星" desc="testing....">
          <unit path="classpath:riskAnalysis/test2.av"/>
        </rule>
        <!-- 无前缀默认类路径 -->
        <rule id="3" name="风险账户8星" desc="testing....">
          <unit path="riskAnalysis/test3.av"/>
        </rule>
      </ruleSet>
    </alatka-rule>
  </root>
  ```
- 完善单元测试
- 优化 README 内容

[v2.24.0 & v2.24.0-jdk17]: https://gitee.com/asuka2001/alatka-messages/compare/v2.23.0-jdk17...v2.24.0-jdk17
