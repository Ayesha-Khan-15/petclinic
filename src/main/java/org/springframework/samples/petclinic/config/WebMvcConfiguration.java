package org.springframework.samples.petclinic.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.format.FormatterRegistry;
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.samples.petclinic.web.PetTypeFormatter;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.handler.SimpleMappingExceptionResolver;

@Configuration
public class WebMvcConfiguration implements WebMvcConfigurer {

    private final ClinicService clinicService;

    public WebMvcConfiguration(ClinicService clinicService) {
        this.clinicService = clinicService;
    }

    @Override
    public void addFormatters(FormatterRegistry registry) {
        registry.addFormatter(new PetTypeFormatter(clinicService));
    }

    @Bean
    public ResourceBundleMessageSource messageSource() {
        ResourceBundleMessageSource messageSource =
                new ResourceBundleMessageSource();

        messageSource.setBasename("messages/messages");

        return messageSource;
    }

    @Bean
    public SimpleMappingExceptionResolver simpleMappingExceptionResolver() {
        SimpleMappingExceptionResolver resolver =
                new SimpleMappingExceptionResolver();

        resolver.setDefaultErrorView("exception");
        resolver.setWarnLogCategory("warn");

        return resolver;
    }
}