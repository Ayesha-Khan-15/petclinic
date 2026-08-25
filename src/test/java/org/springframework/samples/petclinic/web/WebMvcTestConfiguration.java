package org.springframework.samples.petclinic.web;

import org.mockito.Mockito;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.web.servlet.handler.SimpleMappingExceptionResolver;

@TestConfiguration
@ComponentScan(
    basePackages = "org.springframework.samples.petclinic.web",
    includeFilters = @ComponentScan.Filter(
        type = FilterType.ASSIGNABLE_TYPE,
        classes = {
            CrashController.class,
            OwnerController.class,
            PetController.class,
            VetController.class,
            VisitController.class
        }
    ),
    useDefaultFilters = false
)
public class WebMvcTestConfiguration {

    @Bean
    public ClinicService clinicService() {
        return Mockito.mock(ClinicService.class);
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