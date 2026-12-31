package com.alatka.rule.admin;

import com.alatka.common.admin.support.DefaultAuditorAware;
import com.alatka.common.admin.toolkit.RemoteNodeClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.TaskExecutor;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.web.client.RestTemplate;

import java.util.concurrent.ThreadPoolExecutor;

@EnableJpaRepositories
@EntityScan
@ComponentScan
@Configuration
public class AutoConfiguration {

    public static final String REMOTE_NODE_CLIENT_NAME = "ruleRemoteNodeClient";

    @Bean(REMOTE_NODE_CLIENT_NAME)
    public RemoteNodeClient remoteNodeClient() {
        RemoteNodeClient remoteNodeClient = new RemoteNodeClient(restTemplate());
        remoteNodeClient.setTaskExecutor(taskExecutor());
        return remoteNodeClient;
    }

    @Value("${alatka.rule.admin.rest.connectionTimeout:5000}")
    private int connectionTimeout;

    @Value("${alatka.rule.admin.rest.readTimeout:5000}")
    private int readTimeout;

    public static final String REST_TEMPLATE_NAME = "ruleRestTemplate";

    @Bean(REST_TEMPLATE_NAME)
    @ConditionalOnMissingBean(name = REST_TEMPLATE_NAME)
    public RestTemplate restTemplate() {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(connectionTimeout);
        factory.setReadTimeout(readTimeout);

        RestTemplate restTemplate = new RestTemplate();
        restTemplate.setRequestFactory(factory);
        return restTemplate;
    }

    @Value("${alatka.rule.admin.threadPool.corePoolSize:5}")
    private int corePoolSize;

    @Value("${alatka.rule.admin.threadPool.maxPoolSize:10}")
    private int maxPoolSize;

    @Value("${alatka.rule.admin.threadPool.queueCapacity:1}")
    private int queueCapacity;

    @Value("${alatka.rule.admin.threadPool.keepAliveSeconds:600}")
    private int keepAliveSeconds;

    @Value("${alatka.rule.admin.threadPool.threadNamePrefix:alatka-rule-admin-thread-}")
    private String threadNamePrefix;

    public static final String TASK_EXECUTOR_NAME = "ruleTaskExecutor";

    @Bean(TASK_EXECUTOR_NAME)
    @ConditionalOnMissingBean(name = TASK_EXECUTOR_NAME)
    public TaskExecutor taskExecutor() {
        ThreadPoolTaskExecutor taskExecutor = new ThreadPoolTaskExecutor();
        taskExecutor.setCorePoolSize(corePoolSize);
        taskExecutor.setMaxPoolSize(maxPoolSize);
        taskExecutor.setQueueCapacity(queueCapacity);
        taskExecutor.setKeepAliveSeconds(keepAliveSeconds);
        taskExecutor.setThreadNamePrefix(threadNamePrefix);
        taskExecutor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        return taskExecutor;
    }

    @Configuration
    @ConditionalOnMissingBean(name = "jpaAuditingHandler")
    @EnableJpaAuditing(auditorAwareRef = DefaultAuditorAware.BEAN_NAME)
    public static class ParamAdminJpaAutoConfiguration {

        @Bean
        @ConditionalOnMissingBean(name = DefaultAuditorAware.BEAN_NAME)
        public DefaultAuditorAware defaultAuditorAware() {
            return new DefaultAuditorAware();
        }
    }
}
