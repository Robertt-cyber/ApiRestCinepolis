package com.ApiRestCinepolis.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ApiRestCinepolis.model.Peliculas;

public interface PeliculasDao extends JpaRepository<Peliculas, Integer> {
}
