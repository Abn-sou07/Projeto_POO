package br.com.agencia.service;
import br.com.agencia.model.Reserva; import br.com.agencia.repository.ReservaRepository;
public class ReservaService { private final ReservaRepository repositorio; public ReservaService(ReservaRepository repositorio){if(repositorio==null)throw new IllegalArgumentException("Repositório obrigatório.");this.repositorio=repositorio;} public void confirmarESalvar(Reserva reserva){if(reserva==null)throw new IllegalArgumentException("Reserva obrigatória.");reserva.confirmarReserva();repositorio.salvar(reserva);} }
