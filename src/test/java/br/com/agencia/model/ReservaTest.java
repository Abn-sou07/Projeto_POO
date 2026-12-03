package br.com.agencia.model;
import org.junit.jupiter.api.Test; import static org.junit.jupiter.api.Assertions.*;
class ReservaTest {
 private PacoteTuristico pacote(){PacoteTuristico p=new PacoteTuristico("Fim de semana",new Destino("Salvador","Brasil"));p.adicionarServico(new Voo("Gol","Teresina","Salvador",500));p.adicionarServico(new Hospedagem("Hotel Bahia",2,180));return p;}
 @Test void confirmaComCartao(){Reserva r=new Reserva(new Cliente("Ana Souza","ana@email.com","111.111.111-11"),pacote(),new CartaoCredito("4111111111111111","Ana Souza"));r.confirmarReserva();assertEquals(StatusReserva.CONFIRMADA,r.getStatus());assertEquals(860,r.getValorTotal(),0.001);}
 @Test void confirmaComPix(){Reserva r=new Reserva(new Cliente("João Lima","joao@email.com","222.222.222-22"),pacote(),new TransferenciaBancaria("joao@email.com"));r.confirmarReserva();assertEquals(StatusReserva.CONFIRMADA,r.getStatus());}
 @Test void naoConfirmaDuasVezes(){Reserva r=new Reserva(new Cliente("Ana Souza","ana@email.com","333.333.333-33"),pacote(),new TransferenciaBancaria("ana@email.com"));r.confirmarReserva();assertThrows(IllegalStateException.class,r::confirmarReserva);}
 @Test void guardaSomenteQuatroDigitosDoCartao(){CartaoCredito c=new CartaoCredito("4111111111111111","Ana Souza");assertEquals("1111",c.getNumeroCartao());}
}
