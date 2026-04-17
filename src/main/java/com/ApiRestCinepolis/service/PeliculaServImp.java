package com.ApiRestCinepolis.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ApiRestCinepolis.dao.PeliculasDao;
import com.ApiRestCinepolis.model.Peliculas;

@Service
public class PeliculaServImp implements PeliculaServ {
	
	@Autowired
	PeliculasDao peliculasDao;
	
	@Transactional
	@Override
	public boolean guardar(Peliculas pelicula) {
		// TODO Auto-generated method stub
		boolean bandera = false;
		
		for(Peliculas peli : peliculasDao.findAll()) {
			if(peli.getNombre().equals(pelicula.getNombre())) {
				bandera = true;
				break;
			}
		}
		if(!bandera)
			peliculasDao.save(pelicula);
		return bandera;
	}
	@Transactional(readOnly = true)
	@Override
	public List<Peliculas> mostrar() {
		// TODO Auto-generated method stub
		
		List<Peliculas> registros = peliculasDao.findAll();
		return registros;
	}

	@Transactional
	@Override
	public Peliculas buscar(Integer idPelicula) {
		// TODO Auto-generated method stub
		return peliculasDao.findById(idPelicula).orElse(null);
	}

	@Transactional
	@Override
	public boolean editar(Peliculas pelicula) {
		// TODO Auto-generated method stub
		Peliculas peliEnc = buscar(pelicula.getId());
		if(peliEnc !=null) {
			peliculasDao.save(pelicula);
			return true;
		}else
		return false;
	}

	@Override
	public boolean eliminar(Integer idpelicula) {
		// TODO Auto-generated method stub
		if (buscar(idpelicula) !=null) {
			peliculasDao.deleteById(idpelicula);
			return true;
		}else
		return false;
	}

}
