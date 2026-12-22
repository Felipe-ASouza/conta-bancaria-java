import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class Conta {
    private int numeroConta;
    private int numeroAgencia;
    private String nomeCliente;
    private LocalDate dataNascimento;
    private BigDecimal saldo;

    private List<Transacao> extrato = new ArrayList<>();

    public Conta(int numeroConta, int numeroAgencia, String nomeCliente, LocalDate dataNascimento, BigDecimal saldo) {
        this.numeroConta = numeroConta;
        this.numeroAgencia = numeroAgencia;
        this.nomeCliente = nomeCliente;
        this.dataNascimento = dataNascimento;
        this.saldo = saldo;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }
    public int getNumeroConta() {
        return numeroConta;
    }
    public int getNumeroAgencia(){
        return numeroAgencia;
    }
    public String getNomeCliente(){
        return nomeCliente;
    }

    public void sacar(BigDecimal quantidade) {
        if (quantidade.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Valor inválido para saque.");
        }
        if (saldo.compareTo(quantidade) < 0) {
            throw new RuntimeException("Saldo insuficiente");
        }
        saldo = saldo.subtract(quantidade);
        extrato.add(new Transacao("SAQUE", quantidade));
    }
    public void depositar(BigDecimal quantidade){
        if(quantidade.compareTo(BigDecimal.ZERO) <= 0){
            throw new RuntimeException("Valor inválido para deposito.");
        }
        saldo = saldo.add(quantidade);
        extrato.add(new Transacao("DEPOSITO", quantidade));
    }

    public void transferir(Conta destino, BigDecimal quantidade){
        if(destino == null || destino == this){
            throw new RuntimeException("Conta de destino inválida ou inexistente.");
        }
        if(quantidade.compareTo(BigDecimal.ZERO) <= 0){
            throw new RuntimeException("Valor inválido para transferencia");
        }
        this.sacar(quantidade);
        destino.depositar(quantidade);
    }

    public List<Transacao> consultarExtrato(String dataInicio, String dataFim){
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        LocalDate inicio;
        LocalDate fim;
        try {
            inicio = LocalDate.parse(dataInicio, formato);
            fim = LocalDate.parse(dataFim, formato);
        } catch (DateTimeParseException e) {
            throw new RuntimeException("Data inválida. Use o formato dd/MM/yyyy");
        }
        List<Transacao> resultado = new ArrayList<>();
        for(Transacao transacao : extrato){
            LocalDate dia = transacao.getData().toLocalDate();
            if(!dia.isBefore(inicio) && !(dia.isAfter(fim))) {
                resultado.add(transacao);
            }
        }
        return resultado;
    }
}
