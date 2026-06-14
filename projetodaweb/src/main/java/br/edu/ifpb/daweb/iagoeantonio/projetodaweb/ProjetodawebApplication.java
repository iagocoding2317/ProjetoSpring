package br.edu.ifpb.daweb.iagoeantonio.projetodaweb;

import org.springframework.boot.CommandLineRunner;
import br.edu.ifpb.daweb.iagoeantonio.projetodaweb.model.entity.Estudante;
import br.edu.ifpb.daweb.iagoeantonio.projetodaweb.model.entity.Disciplina;
import br.edu.ifpb.daweb.iagoeantonio.projetodaweb.model.repository.EstudanteRepository;
import br.edu.ifpb.daweb.iagoeantonio.projetodaweb.model.repository.DisciplinaRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ProjetodawebApplication implements CommandLineRunner {

	private final EstudanteRepository estudanteRepository;
	private final DisciplinaRepository disciplinaRepository;
	
	public ProjetodawebApplication(EstudanteRepository estudanteRepository, DisciplinaRepository disciplinaRepository) {
		this.estudanteRepository = estudanteRepository;
		this.disciplinaRepository = disciplinaRepository;
	}
	
	public static void main(String[] args) {
		SpringApplication.run(ProjetodawebApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Oi, esse é o meu primeiro projeto");

		Estudante estudante = new Estudante("Iago", "202323", "Informática", "Quarto", 18);
		Disciplina disciplina = new Disciplina("DAWEB", "Elenilson", "201232", "Manhã");

		estudanteRepository.save(estudante);
		estudanteRepository.findAll();
		estudanteRepository.findByMatricula("202323");
		disciplinaRepository.save(disciplina);
		disciplinaRepository.findAll();
		disciplinaRepository.findByCodigo("201232");
}
}