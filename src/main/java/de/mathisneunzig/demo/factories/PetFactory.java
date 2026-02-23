package de.mathisneunzig.demo.factories;

import org.springframework.stereotype.Service;

import de.mathisneunzig.demo.dto.PetDTO;
import de.mathisneunzig.demo.entities.Pet;

/**
 * Factory for creating {@link Pet} entities from API input DTOs.
 */
@Service
public class PetFactory {

	public Pet fromDTO(PetDTO dto) {
		Pet p = new Pet();
		
		p.setName(dto.getName());
		p.setColor(dto.getColor());
		
		return p;
	}

}
