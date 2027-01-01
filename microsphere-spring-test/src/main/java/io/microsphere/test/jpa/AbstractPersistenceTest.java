/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.microsphere.test.jpa;

import io.microsphere.logging.Logger;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import org.hibernate.Hibernate;
import org.junit.jupiter.api.BeforeEach;

import java.util.function.Consumer;

import static io.microsphere.logging.LoggerFactory.getLogger;
import static jakarta.persistence.Persistence.createEntityManagerFactory;

/**
 * The abstract test for JPA
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @see Hibernate
 * @since 1.0.0
 */
public abstract class AbstractPersistenceTest {

    protected final Logger logger = getLogger(this.getClass());

    protected EntityManager entityManager;

    @BeforeEach
    public void setupEntityManager() {
        EntityManagerFactory entityManagerFactory = createEntityManagerFactory(getPersistenceUnitName());
        this.entityManager = entityManagerFactory.createEntityManager();
    }

    /**
     * Get the persistenceUnitName for testing
     *
     * @return non-null
     */
    protected abstract String getPersistenceUnitName();

    protected void doInEntityManager(Consumer<EntityManager> entityManagerConsumer) {
        EntityManager entityManager = this.entityManager;
        EntityTransaction transaction = entityManager.getTransaction();
        try {
            transaction.begin();
            entityManagerConsumer.accept(entityManager);
            transaction.commit();
        } catch (Throwable e) {
            logger.warn(e.getMessage(), e);
            transaction.rollback();
        }
    }
}
