package br.com.dio.desafio.dominio;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

public class Bootcamp {
    private String nome;
    private String descricao;
    private LocalDate dataInicial = LocalDate.now();
    private LocalDate dataFinal = dataInicial.plusDays(45);
    private Set<Dev> devsInscritos = new HashSet<>();
    private Set<Conteudo> conteudos = new LinkedHashSet<>();

    public String getNome() {
	return nome;
    }

    public void setNome(final String pNome) {
	nome = pNome;
    }

    public String getDescricao() {
	return descricao;
    }

    public void setDescricao(final String pDescricao) {
	descricao = pDescricao;
    }

    public LocalDate getDataInicial() {
	return dataInicial;
    }

    public void setDataInicial(final LocalDate pDataInicial) {
	dataInicial = pDataInicial;
    }

    public LocalDate getDataFinal() {
	return dataFinal;
    }

    public void setDataFinal(final LocalDate pDataFinal) {
	dataFinal = pDataFinal;
    }

    public Set<Dev> getDevsInscritos() {
	return devsInscritos;
    }

    public void setDevsInscritos(final Set<Dev> pDevsInscritos) {
	devsInscritos = pDevsInscritos;
    }

    public Set<Conteudo> getConteudos() {
	return conteudos;
    }

    public void setConteudos(final Set<Conteudo> pConteudos) {
	conteudos = pConteudos;
    }

    @Override public boolean equals(final Object pO) {
	if (pO == null || getClass() != pO.getClass()) {
	    return false;
	}
	final Bootcamp bootcamp = (Bootcamp) pO;
	return Objects.equals(nome, bootcamp.nome) && Objects.equals(descricao, bootcamp.descricao)
			&& Objects.equals(dataInicial, bootcamp.dataInicial) && Objects.equals(dataFinal,
			bootcamp.dataFinal) && Objects.equals(devsInscritos, bootcamp.devsInscritos)
			&& Objects.equals(conteudos, bootcamp.conteudos);
    }

    @Override public int hashCode() {
	return Objects.hash(nome, descricao, dataInicial, dataFinal, devsInscritos, conteudos);
    }
}
