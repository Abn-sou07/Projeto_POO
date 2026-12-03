package br.com.agencia.app;
import br.com.agencia.model.*; import br.com.agencia.repository.*; import br.com.agencia.service.ReservaService;
public class Main {
 public static void main(String[] args){try{
  Destino destino=new Destino("Maceió","Brasil"); Voo voo=new Voo("Azul","Teresina","Maceió",780.00); Hospedagem hotel=new Hospedagem("Hotel Mar Azul",5,260.00); Passeio passeio=new Passeio("Piscinas naturais",180.00);
  PacoteTuristico pacote=new PacoteTuristico("Férias em Maceió",destino); pacote.adicionarServico(voo);pacote.adicionarServico(hotel);pacote.adicionarServico(passeio);
  Cliente mariana=new Cliente("Mariana Costa","mariana@email.com","123.456.789-00"); Cliente rafael=new Cliente("Rafael Lima","rafael@email.com","987.654.321-00");
  new DestinoRepository().salvar(destino); ClienteRepository clientes=new ClienteRepository();clientes.salvar(mariana);clientes.salvar(rafael);new PacoteTuristicoRepository().salvar(pacote);
  ReservaRepository reservas=new ReservaRepository(); ReservaService servico=new ReservaService(reservas);
  servico.confirmarESalvar(new Reserva(mariana,pacote,new CartaoCredito("4111111111111111","Mariana Costa")));
  servico.confirmarESalvar(new Reserva(rafael,pacote,new TransferenciaBancaria("rafael@email.com")));
  System.out.println("AGÊNCIA DE TURISMO\n------------------");System.out.println("Destino: "+destino.getDescricao());System.out.println("Pacote: "+pacote.getNome());System.out.println("Serviços:");
  pacote.getServicos().forEach(s->System.out.printf("- %s | R$ %.2f%n",s.getDescricaoServico(),s.getPreco()));System.out.printf("Total do pacote: R$ %.2f%n%n",pacote.calcularPrecoTotal());
  System.out.println("Reservas:");reservas.listarTodas().forEach(r->System.out.printf("Código: %d | Cliente: %s | Status: %s | Total: R$ %.2f | Pagamento: %s%n",r.getCodigoReserva(),r.getCliente().getNome(),r.getStatus(),r.getValorTotal(),r.getMetodoPagamento().getDescricao()));
  System.out.println("\nClientes cadastrados: "+clientes.listarTodos().size());
 }finally{JpaUtil.fechar();}}
}
