package br.com.agencia.model;
import org.junit.jupiter.api.Test; import static org.junit.jupiter.api.Assertions.*;
class PacoteTuristicoTest {
 @Test void somaPrecosDosServicos(){PacoteTuristico p=new PacoteTuristico("Férias",new Destino("Maceió","Brasil"));p.adicionarServico(new Voo("Azul","Teresina","Maceió",700));p.adicionarServico(new Hospedagem("Hotel Central",4,200));p.adicionarServico(new Passeio("City tour",100));assertEquals(1600,p.calcularPrecoTotal(),0.001);}
 @Test void naoCalculaPacoteVazio(){PacoteTuristico p=new PacoteTuristico("Vazio",new Destino("Recife","Brasil"));assertThrows(IllegalStateException.class,p::calcularPrecoTotal);}
 @Test void rejeitaDiariaInvalida(){assertThrows(IllegalArgumentException.class,()->new Hospedagem("Hotel",0,150));}
}
