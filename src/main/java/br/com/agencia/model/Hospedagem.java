package br.com.agencia.model;

import jakarta.persistence.*;

@Entity
@Table(name = "hospedagens")
public class Hospedagem extends ServicoTuristico {
    @Column(nullable = false, length = 120)
    private String nomeHotel;
    @Column(nullable = false)
    private int diarias;
    @Column(nullable = false)
    private double precoPorNoite;

    protected Hospedagem() {
        super();
    }

    public Hospedagem(String nomeHotel, int diarias, double precoPorNoite) {
        if (nomeHotel == null || nomeHotel.isBlank())
            throw new IllegalArgumentException("Hotel obrigatório.");
        if (diarias < 1)
            throw new IllegalArgumentException("Informe ao menos uma diária.");
        if (!Double.isFinite(precoPorNoite) || precoPorNoite < 0)
            throw new IllegalArgumentException("Preço inválido.");
        this.nomeHotel = nomeHotel.trim();
        this.diarias = diarias;
        this.precoPorNoite = precoPorNoite;
    }

    @Override
    public String getDescricaoServico() {
        return "Hospedagem no hotel " + nomeHotel + " por " + diarias + " diária(s)";
    }

    @Override
    public double getPreco() {
        return diarias * precoPorNoite;
    }

    public String getNomeHotel() {
        return nomeHotel;
    }

    public int getDiarias() {
        return diarias;
    }

    public double getPrecoPorNoite() {
        return precoPorNoite;
    }
}
