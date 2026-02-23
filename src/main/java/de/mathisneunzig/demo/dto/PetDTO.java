package de.mathisneunzig.demo.dto;

/**
 * DTO used to create/update courses from API input.
 *
 * <p>Notice how we transfer {@code teacherId} instead of a full Teacher object.
 * This keeps the API simpler and avoids nested entity payload complexity.
 */
public class PetDTO {

	private String name;
	private String color;

	public PetDTO() {
		super();
	}

	public PetDTO(String name, String color) {
		super();
		this.name = name;
		this.color = color;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	@Override
	public String toString() {
		return "PetDTO [name=" + name + ", color=" + color + "]";
	}

}
