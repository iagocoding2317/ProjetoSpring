package br.edu.ifpb.daweb.iagoeantonio.projetodaweb.model.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifpb.daweb.iagoeantonio.projetodaweb.model.entity.Estudante;

public interface EstudanteRepository extends JpaRepository<Estudante, Long> {
	
	List<Estudante> findByNome(String nome);
	List<Estudante> findByMatricula(String matricula);

}
