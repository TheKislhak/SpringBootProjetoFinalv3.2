package com.backlogin.entities;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Talhoes")
public class Talhoes {
	
	public Talhoes() {
		super();
	}
	
	public Talhoes(Long idTalhao, String nomeTalhao, String cultura, String variedade, String estagioIni, Date dataPlantio, Date dataColheita, String notasAdicionais, Sensor sensor) {
		super();
		this.idTalhao = idTalhao;
		this.nomeTalhao = nomeTalhao;
		this.cultura = cultura;
		this.variedade = variedade;
		this.estagioIni = estagioIni;
		this.dataPlantio = dataPlantio;
		this.dataColheita = dataColheita;
		this.notasAdicionais = notasAdicionais;
		this.sensor = sensor;
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idTalhao;
	
	@Column(nullable = false)
	private String nomeTalhao;
	
	@Column(nullable = false)
	private String cultura;
	
	@Column(nullable = false)
	private String variedade;
	
	@Column(nullable = false)
	private String estagioIni;
	
	@Column(nullable = false)
	private Date dataPlantio;
	
	@Column( nullable = false)
	private Date dataColheita;
	
	@Column(nullable = true)
	private String notasAdicionais;
	
	@ManyToOne
	@JoinColumn(name = "idSens", nullable = false)
	private Sensor sensor;
	
	public Long getIdTalhao() {
		return idTalhao;
	}

	public void setIdTalhao(Long idTalhao) {
		this.idTalhao = idTalhao;
	}

	public String getNomeTalhao() {
		return nomeTalhao;
	}

	public void setNomeTalhao(String nomeTalhao) {
		this.nomeTalhao = nomeTalhao;
	}

	public String getCultura() {
		return cultura;
	}

	public void setCultura(String cultura) {
		this.cultura = cultura;
	}

	public String getVariedade() {
		return variedade;
	}

	public void setVariedade(String variedade) {
		this.variedade = variedade;
	}

	public String getEstagioIni() {
		return estagioIni;
	}

	public void setEstagioIni(String estagioIni) {
		this.estagioIni = estagioIni;
	}

	public Date getDataPlantio() {
		return dataPlantio;
	}

	public void setDataPlantio(Date dataPlantio) {
		this.dataPlantio = dataPlantio;
	}

	public Date getDataColheita() {
		return dataColheita;
	}

	public void setDataColheita(Date dataColheita) {
		this.dataColheita = dataColheita;
	}

	public String getNotasAdicionais() {
		return notasAdicionais;
	}

	public void setNotasAdicionais(String notasAdicionais) {
		this.notasAdicionais = notasAdicionais;
	}
	
	public Sensor getSensor() {
	    return sensor;
	}

	public void setSensor(Sensor sensor) {
	    this.sensor = sensor;
	}
}
