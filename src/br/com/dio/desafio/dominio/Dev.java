package br.com.dio.desafio.dominio;

import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;

public class Dev {
    private String nome;
    private Set<Conteudo> conteudosInscritos = new LinkedHashSet<>();
    private Set<Conteudo> conteudosConcluidos = new LinkedHashSet<>();

    public void inscreverBootcamp(Bootcamp bootcamp){
	this.conteudosInscritos.addAll(bootcamp.getConteudos());
	bootcamp.getDevsInscritos().add(this);
    }
    public void progredir(){
	Optional<Conteudo> conteudo = this.conteudosInscritos.stream().findFirst();
	if(conteudo.isPresent()){
	    this.conteudosConcluidos.add(conteudo.get());
	    this.conteudosInscritos.remove(conteudo.get());
	}else{
	    System.err.println("Voce nao esta matriculado em nenhum conteudo");
	}
    }

    public double calcularXp(){
	return this.conteudosConcluidos.stream().mapToDouble(Conteudo :: calcularXp).sum();
    }

    public String getNome() {
	return nome;
    }

    public void setNome(final String pNome) {
	nome = pNome;
    }

    public Set<Conteudo> getConteudosConcluidos() {
	return conteudosConcluidos;
    }

    public void setConteudosConcluidos(final Set<Conteudo> pConteudosConcluidos) {
	conteudosConcluidos = pConteudosConcluidos;
    }

    public Set<Conteudo> getConteudosInscritos() {
	return conteudosInscritos;
    }

    public void setConteudosInscritos(final Set<Conteudo> pConteudosInscritos) {
	conteudosInscritos = pConteudosInscritos;
    }
}
