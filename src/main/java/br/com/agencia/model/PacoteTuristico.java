package br.com.agencia.model;

import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name = "pacotes_turisticos")
public class PacoteTuristico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 120)
    private String nome;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "destino_id", nullable = false)
    private Destino destino;
    @ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    @JoinTable(name = "pacote_servico", joinColumns = @JoinColumn(name = "pacote_id"), inverseJoinColumns = @JoinColumn(name = "servico_id"))
    private List<ServicoTuristico> servicos = new ArrayList<>();

    protected PacoteTuristico() {
    }

    public PacoteTuristico(String nome, Destino destino) {
        if (nome == null || nome.isBlank() || destino == null)
            throw new IllegalArgumentException("Nome e destino são obrigatórios.");
        this.nome = nome.trim();
        this.destino = destino;
        destino.adicionarPacote(this);
    }

    public void adicionarServico(ServicoContratavel servico) {
        if (!(servico instanceof ServicoTuristico concreto))
            throw new IllegalArgumentException("Serviço turístico inválido.");
        if (!servicos.contains(concreto))
            servicos.add(concreto);
    }

    public double calcularPrecoTotal() {
        if (servicos.isEmpty())
            throw new IllegalStateException("O pacote precisa ter pelo menos um serviço.");
        double total = 0;
        for (ServicoContratavel s : servicos)
            total += s.getPreco();
        return total;
    }

    public String getNome() {
        return nome;
    }

    public Destino getDestino() {
        return destino;
    }

    public List<ServicoTuristico> getServicos() {
        return Collections.unmodifiableList(servicos);
    }

    public Long getId() {
        return id;
    }
}
