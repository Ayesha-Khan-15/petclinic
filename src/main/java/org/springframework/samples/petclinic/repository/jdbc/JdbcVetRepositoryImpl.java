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
package org.springframework.samples.petclinic.repository.jdbc;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.model.Vet;
import org.springframework.samples.petclinic.repository.VetRepository;
import org.springframework.samples.petclinic.util.EntityUtils;
import org.springframework.stereotype.Repository;
import org.springframework.context.annotation.Profile;



import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * A simple JDBC-based implementation of the {@link VetRepository} interface.
 *
 * @author Ken Krebs
 * @author Juergen Hoeller
 * @author Rob Harrop
 * @author Sam Brannen
 * @author Thomas Risberg
 * @author Mark Fisher
 * @author Michael Isvy
 * @author Antoine Rey
 */
@Repository
@Profile("jdbc")
public class JdbcVetRepositoryImpl implements VetRepository {

    private final JdbcClient jdbcClient;

    public JdbcVetRepositoryImpl(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    /**
     * Refresh the cache of Vets that the ClinicService is holding.
     */
    @Override
    public Collection<Vet> findAll() {

        /*
         * Step 1:
         * Retrieve ALL vets independently from the specialty relationship.
         *
         * This is important because every vet must be returned, including
         * vets that do not currently have a specialty.
         */
        List<Vet> vets = new ArrayList<>(
                this.jdbcClient.sql(
                                "SELECT id, first_name, last_name " +
                                "FROM vets " +
                                "ORDER BY last_name, first_name")
                        .query(BeanPropertyRowMapper.newInstance(Vet.class))
                        .list());

        /*
         * Temporary diagnostic logging.
         *
         * The failing test reports:
         *
         *   Vet id = 3 not found
         *
         * These statements allow us to verify exactly what the JDBC
         * repository returns before the collection reaches ClinicService.
         *
         * Remove these two blocks after the defect has been diagnosed.
         */
        System.out.println("JDBC vets count = " + vets.size());

        for (Vet vet : vets) {
            System.out.println(
                    "JDBC vet -> id=" + vet.getId()
                            + ", firstName=" + vet.getFirstName()
                            + ", lastName=" + vet.getLastName()
                            + ", specialties=" + vet.getNrOfSpecialties());
        }

        /*
         * Step 2:
         * Retrieve all available specialties.
         */
        List<Specialty> specialties = this.jdbcClient
                .sql("SELECT id, name FROM specialties")
                .query(BeanPropertyRowMapper.newInstance(Specialty.class))
                .list();

        /*
         * Step 3:
         * For every vet, retrieve the specialty IDs from the
         * vet_specialties join table.
         */
        for (Vet vet : vets) {

            List<Integer> vetSpecialtiesIds = this.jdbcClient
                    .sql(
                            "SELECT specialty_id " +
                            "FROM vet_specialties " +
                            "WHERE vet_id = ?")
                    .param(vet.getId())
                    .query(new BeanPropertyRowMapper<Integer>() {

                        @Override
                        public Integer mapRow(ResultSet rs, int row) throws SQLException {
                            return rs.getInt(1);
                        }

                    })
                    .list();

            /*
             * Step 4:
             * Convert specialty IDs into Specialty objects and
             * attach them to the Vet.
             */
            for (Integer specialtyId : vetSpecialtiesIds) {

                Specialty specialty = EntityUtils.getById(
                        specialties,
                        Specialty.class,
                        specialtyId);

                vet.addSpecialty(specialty);
            }
        }

        /*
         * Step 5:
         * Return ALL vets.
         */
        return vets;
    }
}
