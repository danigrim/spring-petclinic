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
package org.springframework.samples.petclinic.vet;

import org.junit.jupiter.api.Test;
import org.springframework.util.SerializationUtils;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Dave Syer
 */
class VetTests {

	@Test
	void serialization() {
		Vet vet = new Vet();
		vet.setFirstName("Zaphod");
		vet.setLastName("Beeblebrox");
		vet.setId(123);
		@SuppressWarnings("deprecation")
		Vet other = (Vet) SerializationUtils.deserialize(SerializationUtils.serialize(vet));
		assertThat(other.getFirstName()).isEqualTo(vet.getFirstName());
		assertThat(other.getLastName()).isEqualTo(vet.getLastName());
		assertThat(other.getId()).isEqualTo(vet.getId());
	}

	@Test
	void addSpecialtyIncreasesCount() {
		Vet vet = new Vet();
		Specialty specialty = new Specialty();
		specialty.setName("radiology");
		vet.addSpecialty(specialty);
		assertThat(vet.getNrOfSpecialties()).isEqualTo(1);
	}

	@Test
	void getSpecialtiesReturnsSortedList() {
		Vet vet = new Vet();
		Specialty s1 = new Specialty();
		s1.setName("radiology");
		Specialty s2 = new Specialty();
		s2.setName("dentistry");
		vet.addSpecialty(s1);
		vet.addSpecialty(s2);
		assertThat(vet.getSpecialties().get(0).getName()).isEqualTo("dentistry");
		assertThat(vet.getSpecialties().get(1).getName()).isEqualTo("radiology");
	}

	@Test
	void nrOfSpecialtiesReturnsZeroByDefault() {
		Vet vet = new Vet();
		assertThat(vet.getNrOfSpecialties()).isZero();
	}

	@Test
	void addDuplicateSpecialtyDoesNotDuplicate() {
		Vet vet = new Vet();
		Specialty specialty = new Specialty();
		specialty.setName("surgery");
		vet.addSpecialty(specialty);
		vet.addSpecialty(specialty);
		assertThat(vet.getNrOfSpecialties()).isEqualTo(1);
	}

	@Test
	void getSpecialtiesReturnsAllAdded() {
		Vet vet = new Vet();
		Specialty s1 = new Specialty();
		s1.setName("surgery");
		Specialty s2 = new Specialty();
		s2.setName("dentistry");
		Specialty s3 = new Specialty();
		s3.setName("radiology");
		vet.addSpecialty(s1);
		vet.addSpecialty(s2);
		vet.addSpecialty(s3);
		assertThat(vet.getSpecialties()).hasSize(3);
	}

}
