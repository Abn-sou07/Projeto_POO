package br.com.agencia.model;

import jakarta.persistence.*;

@Entity
@Table(name = "voos")
public class Voo extends ServicoTuristico {
    @Column(nullable = false, length = 100)
    private String companhiaAerea;
    @Column(nullable = false, length = 100)
    private String origem;
    @Column(nullable = false, length = 100)
    private String destinoVoo;
    @Column(nullable = false)
    private double precoPassagem;

    protected Voo() {
        super();
    }

    public Voo(String companhiaAerea, String origem, String destinoVoo, double precoPassagem) {
        if (companhiaAerea == null || companhiaAerea.isBlank() || origem == null || origem.isBlank()
                || destinoVoo == null || destinoVoo.isBlank())
            throw new IllegalArgumentException("Dados do voo obrigatórios.");
        if (!Double.isFinite(precoPassagem) || precoPassagem < 0)
            throw new IllegalArgumentException("Preço inválido.");
        this.companhiaAerea = companhiaAerea.trim();
        this.origem = origem.trim();
        this.destinoVoo = destinoVoo.trim();
        this.precoPassagem = precoPassagem;
    }

    @Override
    public String getDescricaoServico() {
        return "Voo " + companhiaAerea + ": " + origem + " - " + destinoVoo;
    }

    @Override
    public double getPreco() {
        return precoPassagem;
    }

    public String getCompanhiaAerea() {
        return companhiaAerea;
    }

    public String getOrigem() {
        return origem;
    }

    public String getDestinoVoo() {
        return destinoVoo;
    }
}
