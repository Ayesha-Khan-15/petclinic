/*
 * Copyright 2002-2022 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.springframework.samples.petclinic.service;

import java.util.Collection;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.samples.petclinic.model.Vet;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * <p> Integration test using the jdbc profile.
 *
 * @author Thomas Risberg
 * @author Michael Isvy
 * @see AbstractClinicServiceTests AbstractClinicServiceTests for more details. </p>
 */

@SpringBootTest
@ActiveProfiles({"h2", "jdbc"})
class ClinicServiceJdbcTests extends AbstractClinicServiceTests {

    @Autowired
    private ClinicService clinicService;

    @Test
    void debugClinicService() {

        System.out.println(
                "ACTUAL ClinicService bean = "
                        + clinicService.getClass().getName());

        Collection<Vet> vets = clinicService.findVets();

        System.out.println(
                "ClinicService returned vets = "
                        + vets.size());

        for (Vet vet : vets) {
            System.out.println(
                    "SERVICE vet -> id="
                            + vet.getId()
                            + ", name="
                            + vet.getFirstName()
                            + " "
                            + vet.getLastName()
                            + ", specialties="
                            + vet.getNrOfSpecialties());
        }
    }

}
