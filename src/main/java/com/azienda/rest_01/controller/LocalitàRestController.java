package com.azienda.rest_01.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.azienda.rest_01.model.Località;

@RestController
@RequestMapping(path = "/rest", produces = {"application/json"})
@CrossOrigin(origins = "*")
public class LocalitàRestController {
	private List<Località> locali;
	
	public LocalitàRestController() {
		locali = new ArrayList<Località>();
		locali.add(new Località(1, "Cagliari", 14.0f));
		locali.add(new Località(2, "Roma", 8.0f));
		locali.add(new Località(3, "Perugia", 4.0f));
		locali.add(new Località(4, "Bologna", 5.0f));
		locali.add(new Località(5, "Palermo", 13.0f));
	}
	
	@GetMapping("/elenco")
	public List<Località>elenco() {
		return locali;
	}
	
	@GetMapping("/get/{id}")
	public ResponseEntity<Località> ricercaPerId(@PathVariable("id") Integer id) {
		
		try {
			Località località = getById(id);
			HttpStatus httpStatus = località != null ? HttpStatus.OK : HttpStatus.NOT_FOUND;
			return new ResponseEntity<Località>(località, httpStatus);
		}
		catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<Località>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/get2/{nome}")
	public ResponseEntity<Località> ricercaPerNome(@PathVariable("nome") String nome) {
		
		try {
			Località località = null;
			
			for (Località l : locali) {
				
				if (l.getNome().equalsIgnoreCase(nome)) {
					località = l;
					break;
				}
			}
			HttpStatus httpStatus = località != null ? HttpStatus.OK : HttpStatus.NOT_FOUND;
			return new ResponseEntity<Località>(località, httpStatus);
		}
		catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<Località>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/get3/{temperatura}")
	public ResponseEntity<Località> ricercaPerTemperatura(@PathVariable("temperatura") Float temperatura) {
		
		try {
			Località località = null;
			
			for (Località l : locali) {
				
				if (l.getTemperatura().equals(temperatura)) {
					località = l;
					break;
				}
			}
			HttpStatus httpStatus = località != null ? HttpStatus.OK : HttpStatus.NOT_FOUND;
			return new ResponseEntity<Località>(località, httpStatus);
		}
		catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<Località>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/get4/{param}")
	public List<Località> ricercaParamMaggiore(@PathVariable Float param) {
		List<Località> localiNew = new ArrayList<Località>();
		
		for (Località l : locali) {
			
			if (l.getTemperatura() > param) {
				localiNew.add(l);
			}
		}
		return localiNew;
	}
	
	@GetMapping("/get5/{param}")
	public List<Località> ricercaParamMinore(@PathVariable Float param) {
		List<Località> localiNew = new ArrayList<Località>();
		
		for (Località l : locali) {
			
			if (l.getTemperatura() < param) {
				localiNew.add(l);
			}
		}
		return localiNew;
	}
	
	@PostMapping(path = "/post", consumes = {"application/json"})
	@ResponseStatus(HttpStatus.CREATED)
	public Località inserisci(@RequestBody Località formLocalità) {
		locali.add(formLocalità);
		return formLocalità;
	}
	
	@PutMapping(path = "/put", consumes = {"application/json"})
	public ResponseEntity<Località> aggiornaTotale(@RequestBody Località formLocalità) {
		
		try {
			Località località = getById(formLocalità.getId());
			HttpStatus httpStatus = null;
			
			if (località != null) {
				httpStatus = HttpStatus.OK;
				locali.remove(località);
				locali.add(formLocalità);
				return new ResponseEntity<Località>(località, httpStatus);
			}
			else {
				httpStatus = HttpStatus.NOT_FOUND;
				return new ResponseEntity<Località>(località, httpStatus);
			}
			
		}
		catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<Località>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@PatchMapping(path = "/patch", consumes = {"application/json"})
	public ResponseEntity<Località> aggiornaParziale(@RequestBody Località formLocalità) {
		
		try {
			Località località = getById(formLocalità.getId());
			HttpStatus httpStatus = null;
			
			if (località != null) {
				httpStatus = HttpStatus.OK;

				if (formLocalità.getNome() != null && !formLocalità.getNome().isEmpty()) {
					località.setNome(formLocalità.getNome());
				}
				if (formLocalità.getTemperatura() != null && formLocalità.getTemperatura() != null) {
					località.setTemperatura(formLocalità.getTemperatura());
				}
				return new ResponseEntity<Località>(località, httpStatus);
			}
			else {
				httpStatus = HttpStatus.NOT_FOUND;
				return new ResponseEntity<Località>(località, httpStatus);
			}
		}
		catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<Località>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@DeleteMapping("/delete/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void cancella(@PathVariable("id") Integer id) {
		Località località = getById(id);
		locali.remove(località);
	}
	
	@DeleteMapping("/delete2/{param}")
	public List<Località> cancellaMaggiore(@PathVariable Float param) {
		
		for (Località l : locali) {
			
			if (l.getTemperatura() > param) {
				locali.remove(l);
			}
		}
		return locali;
	}
	
	@DeleteMapping("/delete3/{param}")
	public List<Località> cancellaMinore(@PathVariable Float param) {
		
		for (Località l : locali) {
			
			if (l.getTemperatura() < param) {
				locali.remove(l);
			}
		}
		return locali;
	}
	
	private Località getById(Integer id) {
		Località località = null;
		
		for (Località l : locali) {
			
			if (l.getId().equals(id)) {
				località = l;
				break;
			}
		}
		return località;
	}
}
