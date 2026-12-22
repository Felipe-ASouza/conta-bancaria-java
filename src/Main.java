import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Conta contaA = new Conta(1001, 1, "Ana", LocalDate.of(1995, 5, 10), BigDecimal.ZERO);
        Conta contaB = new Conta(1002, 1, "Bruno", LocalDate.of(1990, 8, 20), BigDecimal.ZERO);

        contaA.depositar(new BigDecimal("500"));
        contaA.sacar(new BigDecimal("50"));
        contaA.transferir(contaB, new BigDecimal("200"));

        System.out.println("Saldo A: " + contaA.getSaldo());
        System.out.println("Saldo B: " + contaB.getSaldo());

        String hoje = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        for (Transacao t : contaA.consultarExtrato(hoje, hoje)) {
            System.out.println(t);
        }
    }
}