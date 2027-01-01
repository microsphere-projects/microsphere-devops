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
package io.microsphere.spring.data.jpa.annotation;

import io.microsphere.spring.context.annotation.BeanCapableImportCandidate;
import io.microsphere.spring.data.jpa.LocalContainerEntityManagerFactoryBeanPostProcessor;
import io.microsphere.spring.data.jpa.event.EntityApplicationListener;
import io.microsphere.spring.data.jpa.event.EntityEventListenerFactory;
import io.microsphere.spring.data.jpa.event.EventPublishingEntityListener;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.ApplicationEventPublisherAware;
import org.springframework.context.annotation.ImportBeanDefinitionRegistrar;
import org.springframework.core.type.AnnotationMetadata;

import static io.microsphere.spring.beans.factory.support.BeanRegistrar.registerBeanDefinition;

/**
 * The {@link BeanDefinition} Registrar for JPA Extension
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @see EnableJpaExtension
 * @see BeanCapableImportCandidate
 * @see ImportBeanDefinitionRegistrar
 * @since 1.0.0
 */
class JpaExtensionRegistrar extends BeanCapableImportCandidate implements ImportBeanDefinitionRegistrar, ApplicationEventPublisherAware {

    @Override
    public void registerBeanDefinitions(AnnotationMetadata importingClassMetadata, BeanDefinitionRegistry registry) {
        registerLocalContainerEntityManagerFactoryBeanPostProcessor(registry);
        registerEntityApplicationListener(registry);
        registerEntityEventListenerFactory(registry);
    }

    private void registerLocalContainerEntityManagerFactoryBeanPostProcessor(BeanDefinitionRegistry registry) {
        registerBeanDefinition(registry, LocalContainerEntityManagerFactoryBeanPostProcessor.class);
    }

    private void registerEntityApplicationListener(BeanDefinitionRegistry registry) {
        registerBeanDefinition(registry, EntityApplicationListener.class);
    }

    private void registerEntityEventListenerFactory(BeanDefinitionRegistry registry) {
        registerBeanDefinition(registry, EntityEventListenerFactory.class);
    }

    @Override
    public void setApplicationEventPublisher(ApplicationEventPublisher applicationEventPublisher) {
        EventPublishingEntityListener.setApplicationEventPublisher(applicationEventPublisher);
    }
}
