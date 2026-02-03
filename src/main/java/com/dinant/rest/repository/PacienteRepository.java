package com.dinant.rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dinant.rest.model.Pacientes;

@Repository
public interface PacienteRepository extends JpaRepository<Pacientes, Long> {
	
}
