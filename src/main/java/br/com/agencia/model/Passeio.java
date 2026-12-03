package br.com.agencia.model;

import jakarta.persistence.*;

@Entity
@Table(name = "passeios")
public class Passeio extends ServicoTuristico {
    @Column(nullable = false, length = 120)
    private String nomePasseio;
    @Column(nullable = false)
    private double precoPasseio;

    protected Passeio() {
        super();
    }

    public Passeio(String nomePasseio, double precoPasseio) {
        if (nomePasseio == null || nomePasseio.isBlank())
            throw new IllegalArgumentException("Nome do passeio obrigatório.");
        if (!Double.isFinite(precoPasseio) || precoPasseio < 0)
            throw new IllegalArgumentException("Preço inválido.");
        this.nomePasseio = nomePasseio.trim();
        this.precoPasseio = precoPasseio;
    }

    @Override
    public String getDescricaoServico() {
        return "Passeio: " + nomePasseio;
    }

    @Override
    public double getPreco() {
        return precoPasseio;
    }

    public String getNomePasseio() {
        return nomePasseio;
    }

    public double getPrecoPasseio() {
        return precoPasseio;
    }
}
