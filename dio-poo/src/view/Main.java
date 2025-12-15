package view;

import java.time.LocalDate;

import br.com.dio.desafio.dominio.Bootcamp;
import br.com.dio.desafio.dominio.Curso;
import br.com.dio.desafio.dominio.Dev;
import br.com.dio.desafio.dominio.Mentoria;

public class Main {

	public static void main(String[] args) {
		
		Curso curso1 = new Curso();
		curso1.setTitulo("Curso Java");
		curso1.setDescricao("Descricao curso Java");
		curso1.setCargaHoraria(8);
		
		Curso curso2 = new Curso();
		curso2.setTitulo("Curso js");
		curso2.setDescricao("Descricao curso js");
		curso2.setCargaHoraria(4);
		System.out.println(curso1.toString());
		
		Mentoria mentoria = new Mentoria();
		mentoria.setTitulo("Mentoria de Java");
		mentoria.setDescricao("Descricao mentoria Java");
		mentoria.setData(LocalDate.now());
		
		Bootcamp bootcamp = new Bootcamp();
		bootcamp.setNome("Bootcamp Java Developer");
		bootcamp.setDescricao("Descricao Bootcamp Java Developer");
		bootcamp.getConteudos().add(curso1);
		bootcamp.getConteudos().add(curso2);
		bootcamp.getConteudos().add(mentoria);
		
		Dev devMarcelo = new Dev();
		devMarcelo.setNome("Marcelo");
		devMarcelo.inscreverBootCamp(bootcamp);
		System.out.println("Conteúdos Inscritos Marcelo: " + devMarcelo.getConteudosInscritos());
		devMarcelo.progredir();
		devMarcelo.progredir();
		System.out.println("-");
		System.out.println("Conteúdos Inscritos Marcelo: " + devMarcelo.getConteudosInscritos());
		System.out.println("Conteúdos Concluidos Marcelo: " + devMarcelo.getConteudosConcluidos());
		System.out.println("XP: " + devMarcelo.calcularTotalXp());
		
		System.out.println("-----");
		
		Dev devWilson = new Dev();
		devWilson.setNome("Wilson");
		devWilson.inscreverBootCamp(bootcamp);
		System.out.println("Conteúdos Inscritos Marcelo: " + devWilson.getConteudosInscritos());
		devWilson.progredir();
		devWilson.progredir();
		devWilson.progredir();
		System.out.println("-");
		System.out.println("Conteúdos Inscritos Wilson: " + devWilson.getConteudosInscritos());
		System.out.println("Conteúdos Concluidos Wilson: " + devWilson.getConteudosConcluidos());
		System.out.println("XP: " + devWilson.calcularTotalXp());
		
	}

}
