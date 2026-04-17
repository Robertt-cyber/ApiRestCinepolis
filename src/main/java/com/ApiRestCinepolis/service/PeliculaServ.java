package com.ApiRestCinepolis.service;

import java.util.List;

import com.ApiRestCinepolis.model.Peliculas;

public interface PeliculaServ {

	public boolean guardar (Peliculas pelicula);
	public List<Peliculas> mostrar();
	public Peliculas buscar (Integer idPelicula);
	public boolean editar (Peliculas pelicula);
	public boolean eliminar(Integer pelicula);
}
