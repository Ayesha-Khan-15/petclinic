package org.springframework.samples.petclinic.config;

import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.samples.petclinic.util.CallMonitoringAspect;

@Configuration
@EnableCaching
@EnableAspectJAutoProxy
public class ToolsConfiguration {

    @Bean(name = "callMonitor")
    public CallMonitoringAspect callMonitor() {
        return new CallMonitoringAspect();
    }

    @Bean
    public CaffeineCacheManager cacheManager() {
        return new CaffeineCacheManager("default", "vets");
    }
}