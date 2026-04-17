package com.ApiRestCinepolis.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "PELICULAS")
@Data
public class Peliculas {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_PELI",columnDefinition = "INT", nullable = false)
	private Integer id;//Poner los datos primitivos parseados
	
	@Column(name = "NOMBRE", columnDefinition = "VARCHAR(90)", nullable = false)
	private String nombre;
	
	@Column(name = "GENERO", columnDefinition = "VARCHAR(90)", nullable = false)
	private String genero;
	
	@Column(name = "PRECIO", columnDefinition = "NUMBER(8,2)", nullable = false)
	private Float precio;
	
	@Column(name = "FECHA_LANZ", columnDefinition = "DATE", nullable = false)
	private LocalDate fechaLanz;

}
