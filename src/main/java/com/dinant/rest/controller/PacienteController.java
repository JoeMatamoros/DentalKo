package com.dinant.rest.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dinant.rest.model.Pacientes;
import com.dinant.rest.repository.PacienteRepository;

@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {
	
	@Autowired
	public PacienteRepository pacienteRepository;
	
	@GetMapping("/getPacientes")
	public List<Pacientes> getPacientes(){
		return pacienteRepository.findAll();	
	}
	
	
	@PostMapping("/savePaciente")
	public ResponseEntity <?> saveDataOacientes(@RequestBody Pacientes pacientes){
		try {
			pacientes.setCreated_date(LocalDateTime.now());
			Pacientes nuevoPaciente = pacienteRepository.save(pacientes);
			return ResponseEntity.status(HttpStatus.CREATED).body(nuevoPaciente);
		}catch(Exception ex) {
			return ResponseEntity
					.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Error al insertar registro" + ex.getMessage());
		}
		
		
	}

}
