import br.com.dio.desafio.dominio.Bootcamp;
import br.com.dio.desafio.dominio.Curso;
import br.com.dio.desafio.dominio.Dev;
import br.com.dio.desafio.dominio.Mentoria;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
	Curso curso = new Curso();
	curso.setCargaHoraria(8);
	curso.setDescricao("descricao curso java");
	curso.setTitulo("curso java");

	Curso curso2 = new Curso();
	curso2.setCargaHoraria(16);
	curso2.setDescricao("descricao curso javascript");
	curso2.setTitulo("curso javascript");

	Mentoria mentoria = new Mentoria();
	mentoria.setData(LocalDate.now());
	mentoria.setDescricao("descricao curso javascript");
	mentoria.setTitulo("curso javascript");

	//	System.out.println(curso);
	//	System.out.println(curso2);
	//	System.out.println(mentoria);
	Bootcamp bootcamp = new Bootcamp();
	bootcamp.setNome("Bootcamp java developer");
	bootcamp.setDescricao("Descricao bootcamp java developer");
	bootcamp.getConteudos().add(curso);
	bootcamp.getConteudos().add(curso2);
	bootcamp.getConteudos().add(mentoria);

	Dev dev1 = new Dev();
	dev1.setNome("Nathan");
	dev1.inscreverBootcamp(bootcamp);
	System.out.println("Conteudos inscritos Nathan" + dev1.getConteudosInscritos());
	dev1.progredir();
	System.out.println("Conteudos inscritos Nathan" + dev1.getConteudosInscritos());
	System.out.println("Conteudos concluidos Nathan" + dev1.getConteudosConcluidos());
	System.out.println("XP: "+dev1.calcularXp());

	Dev dev2 = new Dev();
	dev2.setNome("Natal");
	dev2.inscreverBootcamp(bootcamp);
	System.out.println("Conteudos inscritos Natal" + dev2.getConteudosInscritos());
	dev2.progredir();
	dev2.progredir();
	dev2.progredir();
	System.out.println("Conteudos inscritos Natal" + dev2.getConteudosInscritos());
	System.out.println("Conteudos concluidos Nathan" + dev1.getConteudosConcluidos());
	System.out.println("XP: "+dev2.calcularXp());

    }
}