# Sistema de Agência de Turismo

Trabalho da primeira avaliação de Programação Orientada a Objetos — Estudo de Caso 1. O programa monta pacotes com voo, hospedagem e passeio, cadastra clientes e registra reservas pagas por cartão ou Pix.

## Tecnologias e execução

Java 17, Maven, Jakarta Persistence 3.1, Hibernate 6, H2 em memória e JUnit 5. Não utiliza Spring nem Lombok. Tenha Java 17 e Maven instalados. Na pasta do projeto, execute `mvn test` para os testes e `mvn clean compile exec:java` para iniciar o exemplo. O banco é recriado em memória a cada execução.

## Estrutura

- `model`: entidades, interfaces e regras do domínio.
- `repository`: acesso ao banco com EntityManager e transações.
- `service`: fluxo de confirmação e gravação de reservas.
- `app`: classe Main com dados fictícios para demonstrar o sistema.
- `src/test`: testes das regras de preço e reserva.

## Relações do modelo

| Relação | Implementação |
|---|---|
| Cliente é uma Pessoa | `Cliente extends Pessoa` |
| Voo, Hospedagem e Passeio são serviços | Estendem `ServicoTuristico` e implementam `ServicoContratavel` |
| Cartão e Pix são formas de pagamento | Estendem `FormaPagamento` e implementam `MetodoPagamento` |
| Cliente possui reservas | `@OneToMany` |
| Reserva pertence a cliente e pacote | `@ManyToOne` |
| Pacote pertence a destino | `@ManyToOne` |
| Pacote reúne serviços | `@ManyToMany` |
| Reserva utiliza uma forma de pagamento | `@OneToOne` |

## Conceitos de POO

- **Encapsulamento:** atributos privados e acesso controlado por construtores e métodos.
- **Herança (`extends`):** Cliente herda de Pessoa; serviços herdam de ServicoTuristico; formas de pagamento herdam de FormaPagamento.
- **`this`:** diferencia os atributos do objeto dos parâmetros recebidos no construtor.
- **`super`:** os construtores das subclasses chamam o construtor da classe base.
- **Polimorfismo:** o pacote utiliza os serviços pelo contrato `ServicoContratavel`, e a reserva processa qualquer implementação de `MetodoPagamento`.
- **`@Override`:** marca a implementação de métodos como `getPreco`, `getDescricaoServico` e `processarPagamento`.

## Decisões importantes

O UML da página 1 apresenta Pessoa, Cliente, Destino, Reserva, as interfaces ServicoContratavel e MetodoPagamento, além de Voo, Hospedagem, Passeio, CartaoCredito e TransferenciaBancaria. PacoteTuristico é citado no construtor de Reserva, mas não aparece desenhado; foi incluído para representar os serviços que compõem uma compra.

Como o JPA não persiste interfaces diretamente, foram criadas as classes abstratas `ServicoTuristico` e `FormaPagamento` como bases de persistência, sem remover as interfaces do modelo. A herança dos serviços usa `JOINED`; as formas de pagamento usam `SINGLE_TABLE`.

O pagamento é apenas simulado, sem conexão com operadoras ou bancos. O cartão armazena somente os quatro últimos dígitos. Todos os dados de exemplo são fictícios.

## Regras de negócio

- Campos obrigatórios não podem ficar vazios.
- Preços não podem ser negativos e hospedagem exige ao menos uma diária.
- Um pacote precisa ter serviços para calcular seu preço.
- Uma reserva só pode ser processada uma vez.
- O status fica `CONFIRMADA` se o pagamento aceitar o valor e `RECUSADA` caso contrário.

## Perguntas para revisar

1. **Por que Pessoa é abstrata?** Porque representa dados comuns, mas o sistema trabalha com tipos concretos, como Cliente.
2. **Onde há herança?** Em Cliente/Pessoa, nas classes de serviço e nas formas de pagamento.
3. **O que é encapsulamento?** É proteger os atributos e controlar como eles são acessados ou alterados.
4. **Onde está o polimorfismo?** Nos serviços e nos pagamentos, que são utilizados por meio de interfaces comuns.
5. **Para que serve @Override?** Para indicar que a classe está implementando ou sobrescrevendo um método herdado.
6. **Por que existe ServicoTuristico?** Para oferecer uma classe base que o JPA consiga mapear, mantendo a interface exigida pelo modelo.
7. **Por que guardar só os últimos quatro dígitos do cartão?** Para não armazenar o número completo.
8. **Como o pacote calcula o total?** Soma o retorno de `getPreco()` de cada serviço.
9. **O que acontece ao confirmar uma reserva?** O total é calculado, o pagamento é processado e o status é atualizado.
10. **Qual o papel do Hibernate?** Implementar o JPA e mapear os objetos Java para o banco relacional.
