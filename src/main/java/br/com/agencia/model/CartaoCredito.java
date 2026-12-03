package br.com.agencia.model;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("CARTAO")
public class CartaoCredito extends FormaPagamento {
    @Column(nullable = true, length = 4)
    private String numeroCartao;
    @Column(nullable = false, length = 100)
    private String nomeTitular;

    protected CartaoCredito() {
        super();
    }

    public CartaoCredito(String numeroCartao, String nomeTitular) {
        if (numeroCartao == null || !numeroCartao.replaceAll("\\s", "").matches("\\d{13,19}"))
            throw new IllegalArgumentException("Número de cartão inválido.");
        if (nomeTitular == null || nomeTitular.isBlank())
            throw new IllegalArgumentException("Titular obrigatório.");
        String limpo = numeroCartao.replaceAll("\\s", "");
        this.numeroCartao = limpo.substring(limpo.length() - 4);
        this.nomeTitular = nomeTitular.trim();
    }

    @Override
    public boolean processarPagamento(double valor) {
        return Double.isFinite(valor) && valor > 0 && numeroCartao != null && numeroCartao.length() == 4;
    }

    @Override
    public String getDescricao() {
        return "Cartão de crédito final " + numeroCartao;
    }

    public String getNumeroCartao() {
        return numeroCartao;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }
}
