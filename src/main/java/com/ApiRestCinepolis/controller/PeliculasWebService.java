package com.ApiRestCinepolis.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ApiRestCinepolis.model.Peliculas;
import com.ApiRestCinepolis.service.PeliculaServImp;

@RestController
@RequestMapping(path = "version/v1")
@CrossOrigin
public class PeliculasWebService {
	
	@Autowired
	 PeliculaServImp peliculaServImp;
	
	////http://localhost:9000/version/v1/mostrar
	@GetMapping(path = "mostrar")
	public List<Peliculas> mostrar(){
		return peliculaServImp.mostrar();
	}
	
	//http://localhost:9000/version/v1/guardar
	@PostMapping(path = "guardar")
	public ResponseEntity<?>guardar(@RequestBody Peliculas pelicula){
		try {
			boolean response = peliculaServImp.guardar(pelicula);
			if (response == true)
				return new ResponseEntity<String>("No  se guardo, Ya existe esa pelicula", HttpStatus.OK);
			else
				return new ResponseEntity<Peliculas>(pelicula, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<String>("Error al guardar la pelicula"+ e.getMessage(), HttpStatus.OK);
		}
	}
	//http://localhost:9000/version/v1/buscar
	@PostMapping(path = "buscar")
	public ResponseEntity<?> buscar(@RequestBody Peliculas pelicula) {
		//TODO: process POST request
		Peliculas peliculaEnc = peliculaServImp.buscar(pelicula.getId());
		
		if(peliculaEnc == null)
			return new ResponseEntity<String>("No existe ese esa pelicula", HttpStatus.OK);
		else 
			return new ResponseEntity<Peliculas>(peliculaEnc, HttpStatus.OK);
	}
	//http://localhost:9000/version/v1/editar
	@PostMapping(path = "editar")
	public ResponseEntity<?> editar (@RequestBody Peliculas pelicula) {
		//TODO: process POST request
		try {
			boolean response = peliculaServImp.editar(pelicula);
			
			if(response == false)
				return new ResponseEntity<String>("No existe ese registro para editar", HttpStatus.OK);
			else 
				return new ResponseEntity<Peliculas>(pelicula, HttpStatus.OK);
			
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al editar pelicula" +e.getMessage(),HttpStatus.OK);
		}
	}
	//http://localhost:9000/version/v1/eliminar
	@DeleteMapping("eliminar")
	public ResponseEntity<String> eliminar(@RequestBody Peliculas pelicula) {
		//TODO: process POST request
		try {
			boolean response = peliculaServImp.eliminar(pelicula.getId());
			if (response == false) {
				return new ResponseEntity<String>("No existe la pelicula para eliminar", HttpStatus.OK);
			} else 
				return new ResponseEntity<String>("Se elimino la pelicula", HttpStatus.OK);
	
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al eliminar"+e.getMessage(), HttpStatus.OK);
		}
	}
	
	
}
