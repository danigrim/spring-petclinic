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
package org.springframework.samples.petclinic.owner;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class OwnerTests {

	@Test
	void addNewPetAddsToList() {
		Owner owner = new Owner();
		Pet pet = new Pet();
		pet.setName("Buddy");
		owner.addPet(pet);
		assertThat(owner.getPets()).hasSize(1);
	}

	@Test
	void addExistingPetDoesNotAdd() {
		Owner owner = new Owner();
		Pet pet = new Pet();
		pet.setId(1);
		pet.setName("Buddy");
		owner.addPet(pet);
		assertThat(owner.getPets()).isEmpty();
	}

	@Test
	void getPetByNameReturnsMatch() {
		Owner owner = new Owner();
		Pet pet = new Pet();
		pet.setName("Fido");
		owner.addPet(pet);
		assertThat(owner.getPet("Fido")).isNotNull();
		assertThat(owner.getPet("Fido").getName()).isEqualTo("Fido");
	}

	@Test
	void getPetByNameIsCaseInsensitive() {
		Owner owner = new Owner();
		Pet pet = new Pet();
		pet.setName("Fido");
		owner.addPet(pet);
		assertThat(owner.getPet("fido")).isNotNull();
	}

	@Test
	void getPetByNameReturnsNullWhenNotFound() {
		Owner owner = new Owner();
		assertThat(owner.getPet("Ghost")).isNull();
	}

	@Test
	void getPetByIdReturnsMatch() {
		Owner owner = new Owner();
		Pet pet = new Pet();
		pet.setName("Fido");
		owner.addPet(pet);
		pet.setId(7);
		assertThat(owner.getPet(Integer.valueOf(7))).isEqualTo(pet);
	}

	@Test
	void getPetByIdReturnsNullWhenNotFound() {
		Owner owner = new Owner();
		assertThat(owner.getPet(Integer.valueOf(999))).isNull();
	}

	@Test
	void addVisitDelegatesToPet() {
		Owner owner = new Owner();
		Pet pet = new Pet();
		pet.setName("Fido");
		owner.addPet(pet);
		pet.setId(1);

		Visit visit = new Visit();
		visit.setDescription("checkup");
		owner.addVisit(1, visit);

		assertThat(pet.getVisits()).hasSize(1);
	}

	@Test
	void addVisitThrowsWhenPetIdIsNull() {
		Owner owner = new Owner();
		Visit visit = new Visit();
		assertThatThrownBy(() -> owner.addVisit(null, visit)).isInstanceOf(IllegalArgumentException.class);
	}

	@Test
	void addVisitThrowsWhenVisitIsNull() {
		Owner owner = new Owner();
		assertThatThrownBy(() -> owner.addVisit(1, null)).isInstanceOf(IllegalArgumentException.class);
	}

	@Test
	void addVisitThrowsWhenPetNotFound() {
		Owner owner = new Owner();
		Visit visit = new Visit();
		visit.setDescription("checkup");
		assertThatThrownBy(() -> owner.addVisit(999, visit)).isInstanceOf(IllegalArgumentException.class);
	}

	@Test
	void toStringContainsOwnerFields() {
		Owner owner = new Owner();
		owner.setFirstName("Joe");
		owner.setLastName("Bloggs");
		owner.setAddress("123 Main St");
		owner.setCity("Springfield");
		owner.setTelephone("1234567890");
		String result = owner.toString();
		assertThat(result).contains("Joe");
		assertThat(result).contains("Bloggs");
		assertThat(result).contains("123 Main St");
		assertThat(result).contains("Springfield");
		assertThat(result).contains("1234567890");
	}

}
