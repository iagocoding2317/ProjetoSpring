package br.edu.ifpb.daweb.iagoeantonio.projetodaweb.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifpb.daweb.iagoeantonio.projetodaweb.model.entity.Disciplina;

import java.util.List;


public interface DisciplinaRepository extends JpaRepository<Disciplina, Long> {
	List<Disciplina> findByNome(String nome);
	List<Disciplina> findByCodigo(String codigo);

}
