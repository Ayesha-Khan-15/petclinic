package org.springframework.samples.petclinic.service;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.samples.petclinic.config.SpringDataJpaConfiguration;

@Configuration
@Import(SpringDataJpaConfiguration.class)
public class SpringDataJpaTestConfiguration {
}