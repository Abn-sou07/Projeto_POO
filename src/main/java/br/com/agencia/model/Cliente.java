package br.com.agencia.model;

import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name = "clientes", uniqueConstraints = @UniqueConstraint(columnNames = "cpf"))
public class Cliente extends Pessoa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 14)
    private String cpf;
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL)
    private List<Reserva> reservas = new ArrayList<>();

    protected Cliente() {
        super();
    }

    public Cliente(String nome, String email, String cpf) {
        super(nome, email);
        if (cpf == null || cpf.isBlank())
            throw new IllegalArgumentException("CPF obrigatório.");
        this.cpf = cpf.trim();
    }

    public String getCpf() {
        return cpf;
    }

    public Long getId() {
        return id;
    }

    public List<Reserva> getReservas() {
        return Collections.unmodifiableList(reservas);
    }

    public void adicionarReserva(Reserva r) {
        if (r == null)
            throw new IllegalArgumentException("Reserva nula.");
        if (!reservas.contains(r))
            reservas.add(r);
    }
}
