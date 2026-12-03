package br.com.agencia.model;

import jakarta.persistence.*;
import java.util.concurrent.atomic.AtomicInteger;

@Entity
@Table(name = "reservas")
public class Reserva {
    private static final AtomicInteger PROXIMO_CODIGO = new AtomicInteger(1000);
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private int codigoReserva;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pacote_id", nullable = false)
    private PacoteTuristico pacote;
    @OneToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "forma_pagamento_id", nullable = false, unique = true)
    private FormaPagamento formaPagamento;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatusReserva status;
    @Column(nullable = false)
    private double valorTotal;

    protected Reserva() {
    }

    public Reserva(Cliente cliente, PacoteTuristico pacote, MetodoPagamento metodoPagamento) {
        if (cliente == null || pacote == null || metodoPagamento == null)
            throw new IllegalArgumentException("Cliente, pacote e pagamento são obrigatórios.");
        if (!(metodoPagamento instanceof FormaPagamento forma))
            throw new IllegalArgumentException("Forma de pagamento incompatível.");
        this.codigoReserva = PROXIMO_CODIGO.getAndIncrement();
        this.cliente = cliente;
        this.pacote = pacote;
        this.formaPagamento = forma;
        this.status = StatusReserva.PENDENTE;
        this.valorTotal = 0;
        cliente.adicionarReserva(this);
    }

    public void confirmarReserva() {
        if (status != StatusReserva.PENDENTE)
            throw new IllegalStateException("Esta reserva já foi processada.");
        this.valorTotal = pacote.calcularPrecoTotal();
        this.status = formaPagamento.processarPagamento(valorTotal) ? StatusReserva.CONFIRMADA : StatusReserva.RECUSADA;
    }

    public int getCodigoReserva() {
        return codigoReserva;
    }

    public StatusReserva getStatus() {
        return status;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public PacoteTuristico getPacote() {
        return pacote;
    }

    public MetodoPagamento getMetodoPagamento() {
        return formaPagamento;
    }

    public Long getId() {
        return id;
    }
}
