package br.edu.ifsuldeminas.mch.web3.springcrud.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "instruments")
public class Instrument {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;

	@NotBlank(message = "Nome do instrumento não pode ser vazio.")
	private String name;

	@NotBlank(message = "Marca não pode ser vazia.")
	private String brand;

	@NotBlank(message = "Categoria não pode ser vazia.")
	private String category;

	@NotBlank(message = "Estado de conservação não pode ser vazio.")
	private String conservationState;

	public Instrument() {
		setId(0);
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getConservationState() {
		return conservationState;
	}

	public void setConservationState(String conservationState) {
		this.conservationState = conservationState;
	}
}
