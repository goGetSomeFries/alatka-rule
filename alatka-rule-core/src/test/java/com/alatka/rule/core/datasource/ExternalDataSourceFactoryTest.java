package com.alatka.rule.core.datasource;

import com.alatka.rule.core.context.RuleDataSourceDefinition;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.mockito.internal.util.reflection.ReflectionMemberAccessor;

import javax.sql.DataSource;
import java.util.Map;

public class ExternalDataSourceFactoryTest {

    @Test
    @DisplayName("单例")
    void test01() {
        ExternalDataSourceFactory instance1 = ExternalDataSourceFactory.getInstance();
        ExternalDataSourceFactory instance2 = ExternalDataSourceFactory.getInstance();

        Assertions.assertSame(instance1, instance2);
    }

    @Test
    @DisplayName("init()")
    void test02() {
        ExternalDataSourceFactory instance = ExternalDataSourceFactory.getInstance();
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.init(new DefaultExternalDataSource()));
        DataSource dataSource = Mockito.mock(DataSource.class);
        Assertions.assertDoesNotThrow(() -> instance.init(new DatabaseExternalDataSource(dataSource)));
    }

    @Test
    @DisplayName("ExternalDataSourceFactory()")
    void test03() {
        ExternalDataSourceFactory instance = ExternalDataSourceFactory.getInstance();
        ExternalDataSource externalDataSource = instance.getExternalDataSource(RuleDataSourceDefinition.Type.current);
        Assertions.assertInstanceOf(DefaultExternalDataSource.class, externalDataSource);
    }

    @Test
    @DisplayName("getExternalDataSource()")
    void test04() throws NoSuchFieldException, IllegalAccessException {
        ExternalDataSourceFactory instance = ExternalDataSourceFactory.getInstance();
        ReflectionMemberAccessor accessor = new ReflectionMemberAccessor();
        Map<RuleDataSourceDefinition.Type, ExternalDataSource> externalDataSourceMap =
                (Map<RuleDataSourceDefinition.Type, ExternalDataSource>) accessor.get(ExternalDataSourceFactory.class.getDeclaredField("externalDataSourceMap"), instance);
        externalDataSourceMap.clear();
        DefaultExternalDataSource externalDataSource = new DefaultExternalDataSource();
        instance.init(externalDataSource);

        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.getExternalDataSource(RuleDataSourceDefinition.Type.database));
        Assertions.assertSame(externalDataSource, instance.getExternalDataSource(RuleDataSourceDefinition.Type.current));
    }

}
