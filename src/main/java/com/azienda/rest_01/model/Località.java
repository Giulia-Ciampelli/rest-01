package com.azienda.rest_01.model;

public class Località {
	private Integer id;
	private String nome;
	private Float temperatura;
	
	public Località(Integer id, String nome, Float temperatura) {
		this.id = id;
		this.nome = nome;
		this.temperatura = temperatura;
	}

	public Integer getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public Float getTemperatura() {
		return temperatura;
	}
	
	public void setId(Integer id) {
		this.id = id;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}

	public void setTemperatura(Float temperatura) {
		this.temperatura = temperatura;
	}

	@Override
	public String toString() {
		return "Località [id=" + id + ", nome=" + nome + ", temperatura=" + temperatura + "]";
	}
}
