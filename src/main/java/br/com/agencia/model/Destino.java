package br.com.agencia.model;

import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name = "destinos")
public class Destino {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 100)
    private String nome;
    @Column(nullable = false, length = 80)
    private String pais;
    @OneToMany(mappedBy = "destino")
    private List<PacoteTuristico> pacotes = new ArrayList<>();

    protected Destino() {
    }

    public Destino(String nome, String pais) {
        if (nome == null || nome.isBlank() || pais == null || pais.isBlank())
            throw new IllegalArgumentException("Nome e país são obrigatórios.");
        this.nome = nome.trim();
        this.pais = pais.trim();
    }

    public String getNome() {
        return nome;
    }

    public String getPais() {
        return pais;
    }

    public String getDescricao() {
        return nome + " - " + pais;
    }

    public Long getId() {
        return id;
    }

    public List<PacoteTuristico> getPacotes() {
        return Collections.unmodifiableList(pacotes);
    }

    public void adicionarPacote(PacoteTuristico p) {
        if (p != null && !pacotes.contains(p))
            pacotes.add(p);
    }
}
