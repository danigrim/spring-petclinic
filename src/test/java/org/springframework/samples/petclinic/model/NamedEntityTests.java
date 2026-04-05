/*
 * Copyright 2012-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.springframework.samples.petclinic.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Locale;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;

class NamedEntityTests {

	@Test
	void getNameReturnsSetName() {
		NamedEntity entity = new NamedEntity() {
		};
		entity.setName("radiology");
		assertThat(entity.getName()).isEqualTo("radiology");
	}

	@Test
	void toStringReturnsName() {
		NamedEntity entity = new NamedEntity() {
		};
		entity.setName("surgery");
		assertThat(entity.toString()).isEqualTo("surgery");
	}

	@Test
	void toStringReturnsNullPlaceholderWhenNameIsNull() {
		NamedEntity entity = new NamedEntity() {
		};
		assertThat(entity.toString()).isEqualTo("<null>");
	}

	@Test
	void shouldNotValidateWhenNameIsBlank() {
		LocaleContextHolder.setLocale(Locale.ENGLISH);
		NamedEntity entity = new NamedEntity() {
		};
		entity.setName("");

		LocalValidatorFactoryBean localValidatorFactoryBean = new LocalValidatorFactoryBean();
		localValidatorFactoryBean.afterPropertiesSet();
		Validator validator = localValidatorFactoryBean;

		Set<ConstraintViolation<NamedEntity>> violations = validator.validate(entity);
		assertThat(violations).hasSize(1);
		assertThat(violations.iterator().next().getMessage()).isEqualTo("must not be blank");
	}

}
