package de.mathisneunzig.demo.entities;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

/**
 * Entity that represents a pet in the domain model.
 */
@Entity
@Table(name = "pets")
public class Pet {

	@Id
	@Column(columnDefinition = "VARBINARY(16)")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private UUID id;

	@Column 
	@NotBlank 
	private String name;
	
	@Column 
	@NotBlank 
	private String color;

	public Pet(@NotBlank String name, @NotBlank String color) {
		super();
		this.name = name;
		this.color = color;
	}

	public Pet() {
		super();
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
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
		return "Pet [id=" + id + ", name=" + name + ", color=" + color + "]";
	}

}
