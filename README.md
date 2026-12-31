# alatka-rule

> 基于 AviatorScript 实现的 Java 规则引擎，只包括核心逻辑，小巧灵活，无过多依赖，能够快速与应用集成；可在线部署，支持蓝绿发布；
> 零代码开发，支持多种规则配置方式；支持多种外部数据源配置，适用于风控等场景。

> [AviatorScript](https://github.com/killme2008/aviatorscript) 是一种高性能、轻量级的Java语言实现的表达式计算引擎，它允许在运行时动态执行字符串形式的表达式。

[![JDK](https://img.shields.io/badge/JDK-8+-orange?style=flat)]()
[![Version](https://img.shields.io/badge/version-2.25.0-brightgreen?style=flat)](https://github.com/goGetSomeFries/alatka-rule/releases/tag/v2.25.0)
[![Stars](https://img.shields.io/github/stars/goGetSomeFries/alatka-rule?style=flat&logo=github)](https://github.com/goGetSomeFries/alatka-rule/stargazers)
[![Gitee Stars](https://gitee.com/asuka2001/alatka-rule/badge/star.svg?theme=dark)](https://gitee.com/asuka2001/alatka-rule/stargazers)
[![Aliyun Packages](https://img.shields.io/badge/Maven%20Repo-阿里云制品仓库-orange?logo=alibabacloud)](https://gitee.com/asuka2001/alatka-rule/wikis/%E4%B8%89%E3%80%81%E5%9F%BA%E7%A1%80%E4%BB%8B%E7%BB%8D/1%E3%80%81maven%E5%9D%90%E6%A0%87%E5%BC%95%E5%85%A5)
[![GitHub Packages](https://img.shields.io/badge/Maven%20Repo-Github%20Packages-2dba4e?logo=github)](https://github.com/goGetSomeFries?tab=packages&repo_name=alatka-rule)
<br>
[![codecov](https://codecov.io/gh/goGetSomeFries/alatka-rule/branch/master/graph/badge.svg?token=R77QPXG8G4)](https://codecov.io/gh/goGetSomeFries/alatka-rule)
[![Test Coverage](https://github.com/goGetSomeFries/alatka-rule/actions/workflows/test-coverage.yml/badge.svg?branch=master)](https://github.com/goGetSomeFries/alatka-rule/actions/workflows/test-coverage.yml)
[![Publish Release](https://github.com/goGetSomeFries/alatka-rule/actions/workflows/publish-release-jdk8.yml/badge.svg?event=release)](https://github.com/goGetSomeFries/alatka-rule/actions/workflows/publish-release-jdk8.yml)
[![Publish Snapshot](https://github.com/goGetSomeFries/alatka-rule/actions/workflows/publish-snapshot-jdk8.yml/badge.svg)](https://github.com/goGetSomeFries/alatka-rule/actions/workflows/publish-snapshot-jdk8.yml)

## 功能特性

- **规则配置方式多样**：支持 **Yaml** / **Xml** / **数据库** 三种配置方式
- **规则动态部署**：零代码开发，可在线部署，支持蓝绿发布
- **支持多种外部数据源**：**数据库** / **redis** / ~~Elasticsearch~~ / ~~MongoDB~~ 等
- **小巧灵活**：只包括核心逻辑，整体包大小40k，并提供 Spring Boot starter，可快速与应用集成

## 使用场景

- 风控类欺诈风险识别
- 营销类客户评分
- 合规管理审计风险评估

## 项目结构

| 模块                                  | 描述                                                |
|-------------------------------------|---------------------------------------------------|
| **alatka-rule-core**                | 规则引擎核心模块，包括规则配置解析和规则执行                            |
| **alatka-rule-spring-boot-starter** | Spring Boot 对 **alatka-rule-core** 自动装配支持         |
| **alatka-rule-aviator-extended**    | **AviatorScript** 扩展模块，支持 **AviatorScript** 自定义函数 |
| **alatka-rule-admin**               | 后台管理模块，提供规则相关功能维护及在线测试验证等功能                       |
| **alatka-rule-example**             | 使用示例（Spring Boot Web 项目，可以直接运行）                   |

## 版本对应关系

| alatka-rule | alatka / alatka-dependencies / alatka-admin-common |
|-------------|----------------------------------------------------|
| `2.25.0`    | `2.2.0`                                            |
| `2.24.0`    | `2.0.0`~`2.1.0`                                    |
| `2.23.0`    | `1.90.0`~`1.92.0`                                  |
| `2.22.0`    | `1.85.0`~`1.89.0`                                  |
| `2.21.0`    | `1.81.0`~`1.84.0`                                  |
| `2.20.0`    | `1.77.0`~`1.80.0`                                  |
| `2.19.0`    | `1.74.0`~`1.76.0`                                  |
| `2.18.0`    | `1.73.0`                                           |
| `2.17.0`    | `1.69.0`~`1.72.0`                                  |
| `2.16.0`    | `1.68.0`                                           |
| `2.15.0`    | `1.64.0`~`1.67.0`                                  |
| `2.14.0`    | `1.63.0`                                           |
| `2.13.0`    | `1.61.0`~`1.62.0`                                  |
| `2.12.0`    | `1.59.0`~`1.60.0`                                  |
| `2.11.0`    | `1.57.0`~`1.58.0`                                  |
| `2.10.0`    | `1.56.0`                                           |
| `2.9.0`     | `1.54.0`~`1.55.0`                                  |
| `2.8.0`     | `1.53.0`                                           |
| `2.7.0`     | `1.51.0`~`1.52.0`                                  |
| `2.6.0`     | `1.50.0`                                           |
| `2.5.0`     | `1.49.0`                                           |
| `2.4.0`     | `1.48.0`                                           |
| `2.3.0`     | `1.46.0`~`1.47.0`                                  |
| `2.2.0`     | `1.42.0`~`1.45.0`                                  |
| `2.1.0`     | `1.41.0`                                           |
| `2.0.0`     | `1.38.0`~`1.40.0`                                  |
| `1.4.0`     | `1.32.0`~`1.37.0`                                  |
| `1.3.0`     | `1.21.0`~`1.31.0`                                  |
| `1.2.0`     | `1.14.0`~`1.20.0`                                  |
| `1.1.0`     | `1.9.0`~`1.13.0`                                   |
| `1.0.0`     | `1.8.0`                                            |
| `0.7.0`     | `1.6.0`~`1.7.0`                                    |
| `0.6.0`     | `1.5.0`                                            |
| `0.5.0`     | `1.4.0`                                            |
| `0.4.0`     | `1.3.0`                                            |
| `0.3.0`     | `1.2.0`                                            |
| `0.2.0`     | `1.1.0`                                            |
| `0.1.0`     | `1.0.8`                                            |

### 制品依赖配置

`alatka-rule`及`alatka` 相关制品已上传至 **阿里云制品仓库** 和 **GitHub Packages**，
构建或依赖`alatka-rule`需进行如下配置：
[ 👉 maven引入相关依赖](https://gitee.com/asuka2001/alatka-rule/wikis/%E4%B8%89%E3%80%81%E5%9F%BA%E7%A1%80%E4%BB%8B%E7%BB%8D/1%E3%80%81maven%E5%9D%90%E6%A0%87%E5%BC%95%E5%85%A5)

### JDK 版本说明

> 本项目同时提供 **[JDK 8](https://gitee.com/asuka2001/alatka-rule/tree/master)** 与
> **[JDK 17](https://gitee.com/asuka2001/alatka-rule/tree/master-jdk17)** 两个版本，两个版本功能一致，仅编译目标不同；
> 请根据你的运行环境选择对应版本。具体参考
> [ 👉 Spring Boot 3.x支持](https://gitee.com/asuka2001/alatka-rule/wikis/%E5%9B%9B%E3%80%81%E8%BF%9B%E9%98%B6%E7%9F%A5%E8%AF%86/13%E3%80%81Spring%20Boot%203.x%E6%94%AF%E6%8C%81)

## 入门示例

### 1. Maven 引入坐标

```xml

<dependencies>
    <dependency>
        <groupId>com.alatka.rule</groupId>
        <artifactId>alatka-rule-core</artifactId>
        <version>2.25.0</version>
    </dependency>

    <!-- yaml配置方式 -->
    <dependency>
        <groupId>com.fasterxml.jackson.dataformat</groupId>
        <artifactId>jackson-dataformat-yaml</artifactId>
        <version>2.13.5</version>
    </dependency>
</dependencies>
```

### 2. 规则配置

- 文件内容

```yaml
alatka.rule:
  name: 风控规则组 # 规则组名称
  ruleSet:
    - id: "1" # 规则id
      name: "风险账户10星"  # 规则名称
      desc: "消费金额大于7000.00，则触发规则" # 规则描述
      units:
        - expression: "v_amount > 7000" # aviator表达式
    - id: "2"
      name: "风险账户9星"
      desc: "消费金额大于1000.00，则触发规则"
      units:
        - expression: "v_amount > 1000"
    - id: "3"
      name: "风险账户8星"
      desc: "消费金额大于8000.00，则触发规则"
      units:
        - expression: "v_amount > 8000"
```

- 文件名称

```
antiFraud.rule.yaml
```

### 3. 加载规则配置文件

```java
// 全局执行一次
// antiFraud.rule.yaml 文件放在 META-INF/rules 目录下
RuleDefinitionBuilder ruleDefinitionBuilder = new YamlRuleDefinitionBuilder("META-INF/rules");
ruleDefinitionBuilder.

build();
```

### 4. 执行规则

```java
// 规则入参
Map<String, Object> param = new HashMap<>();
param.

put("v_amount",2000);

// antiFraud为 规则配置文件 antiFraud.rule.yaml 前缀
RuleEngine ruleEngine = new RuleEngine();

List<RuleDefinition> result = ruleEngine.execute("antiFraud", param);
System.out.

println(result);
```

结果输出：

```
[{id='2', name='风险账户9星', priority='0', score='0'}]
```

## 更多资源

### [📖 - Wiki 文档](https://gitee.com/asuka2001/alatka-rule/wikis)

### [🚀 - 一键快速试用](https://gitee.com/asuka2001/alatka-rule/wikis/%E4%B8%80%E3%80%81%E4%B8%80%E9%94%AE%E8%AF%95%E7%94%A8)

### [📋 - 版本变更说明](CHANGELOG.md)

### [🔗 - GitHub 仓库](https://github.com/goGetSomeFries/alatka-rule)

## 致谢

如果觉得好用，欢迎推荐给身边同事同学朋友；也欢迎各位的 Issue 和 star，问题会及时回复，再次感谢大家的支持！
