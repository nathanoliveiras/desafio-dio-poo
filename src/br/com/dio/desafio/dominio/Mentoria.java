package br.com.dio.desafio.dominio;

import java.time.LocalDate;

public class Mentoria extends Conteudo {
    private LocalDate data;

    public LocalDate getData() {
        return data;
    }

    public void setData(final LocalDate pData) {
        data = pData;
    }

    @Override public double calcularXp() {
        return 0;
    }
}
