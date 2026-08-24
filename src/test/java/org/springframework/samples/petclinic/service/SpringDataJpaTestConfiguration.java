package org.springframework.samples.petclinic.service;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.ImportResource;
import org.springframework.samples.petclinic.config.SpringDataJpaConfiguration;

@Configuration
@ImportResource("classpath:spring/business-config.xml")
@Import(SpringDataJpaConfiguration.class)
public class SpringDataJpaTestConfiguration {
}