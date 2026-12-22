# Conta Bancária em Java

Projeto de estudo em Java, feito com ajuda de IA enquanto retomo a programação.
O objetivo é praticar orientação a objetos, validações e manipulação de datas.

## O que o projeto faz

- Cria contas com número, agência, nome do cliente, data de nascimento e saldo
- Deposita e saca valores, com validação (valor positivo e saldo suficiente)
- Transfere valores entre contas
- Registra cada movimentação em um extrato
- Consulta o extrato por período, informando as datas no formato `dd/MM/yyyy`

## Estrutura

| Arquivo | Função |
|---|---|
| `Conta.java` | Dados da conta, operações (sacar, depositar, transferir) e consulta de extrato |
| `Transacao.java` | Uma movimentação do extrato (data, tipo e valor) |
| `Main.java` | Exemplo de uso das classes |

## Como rodar

Requisito: JDK 17 ou superior.

**No IntelliJ:** abra o projeto e execute a classe `Main`.

**Pelo terminal**, na raiz do projeto:

```
javac -d out src/*.java
java -cp out Main
```

## Exemplo de uso

```java
Conta contaA = new Conta(1001, 1, "Ana", LocalDate.of(1995, 5, 10), 0);
Conta contaB = new Conta(1002, 1, "Bruno", LocalDate.of(1990, 8, 20), 0);

contaA.depositar(500);
contaA.sacar(50);
contaA.transferir(contaB, 200);

contaA.consultarExtrato("21/12/2026", "21/12/2026");
```

Saída esperada:

```
Saldo A: 250.0
Saldo B: 200.0
```

## Próximos passos

- [ ] Criar testes com JUnit
- [ ] Fazer um menu interativo no console
- [ ] Migrar para Spring Boot com banco de dados

## Aprendizados

- Uso de construtores, getters e encapsulamento
- Tratamento de exceções com `try/catch`
- Conversão de texto em data com `DateTimeFormatter` e `LocalDate`
- Reaproveitamento de métodos (`transferir` usa `sacar` e `depositar`)