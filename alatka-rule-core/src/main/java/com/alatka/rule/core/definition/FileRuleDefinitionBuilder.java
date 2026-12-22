package com.alatka.rule.core.definition;

import com.alatka.rule.core.context.RuleGroupDefinition;
import com.alatka.rule.core.support.FileWrapper;
import com.alatka.rule.core.util.FileUtil;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 文件规则构建器
 *
 * @author whocares
 * @see XmlRuleDefinitionBuilder
 * @see YamlRuleDefinitionBuilder
 */
public abstract class FileRuleDefinitionBuilder extends AbstractRuleDefinitionBuilder<FileWrapper> {

    private static final String SUFFIX = ".rule";

    private final String pathExpression;

    protected Map<String, Object> rootModel;

    public FileRuleDefinitionBuilder() {
        this("");
    }

    public FileRuleDefinitionBuilder(String pathExpression) {
        this.pathExpression = pathExpression;
    }

    @Override
    protected List<FileWrapper> getSources() {
        return Arrays.stream(suffix())
                .flatMap(fileSuffix -> {
                    List<FileWrapper> list;
                    String suffix = SUFFIX + fileSuffix;
                    if (pathExpression.startsWith(PREFIX_FILE_PATH)) {
                        list = FileUtil.getFileSystemFilesContent(pathExpression.substring(PREFIX_FILE_PATH.length()), suffix);
                    } else {
                        String classpath = pathExpression.startsWith(PREFIX_CLASSPATH) ?
                                pathExpression.substring(PREFIX_CLASSPATH.length()) : pathExpression;
                        list = FileUtil.getClasspathFilesContent(classpath, suffix, this.getClass().getClassLoader());
                    }
                    return list.stream();
                })
                .collect(Collectors.toList());
    }

    @Override
    protected void doPreProcess(FileWrapper source) {
        this.rootModel = this.initRootModel(source);
    }

    @Override
    protected Map<String, Object> doBuildRuleGroupDefinition(FileWrapper source) {
        String fileName = source.getName();

        String id = fileName.substring(0, fileName.lastIndexOf(SUFFIX));
        String name = this.getValueWithMap(this.rootModel, "name");
        String type = this.getValueWithMap(this.rootModel, "type", RuleGroupDefinition.Type.all.name());
        boolean enabled = this.getValueWithMap(this.rootModel, "enabled", true);

        Map<String, Object> result = new HashMap<>();
        result.put("id", id);
        result.put("name", name);
        result.put("enabled", enabled);
        result.put("type", type);
        return result;
    }

    @Override
    protected void postProcess() {
        // 释放对象
        this.rootModel.clear();
        this.rootModel = null;
    }

    /**
     * 初始化配置
     *
     * @param source 配置源
     * @return 配置Map对象
     */
    protected abstract Map<String, Object> initRootModel(FileWrapper source);

    /**
     * 文件后缀
     *
     * @return 文件后缀集合
     */
    protected abstract String[] suffix();

}
