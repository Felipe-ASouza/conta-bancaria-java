import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transacao {
    private LocalDateTime data;
    private String tipo;
    private BigDecimal valor;

    public Transacao(String tipo, BigDecimal valor){
        this.data = LocalDateTime.now(); //Pega a data atual
        this.tipo = tipo;
        this.valor = valor;
    }

    public LocalDateTime getData(){
        return data;
    }

    @Override
    public String toString(){
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return data.format(formato) + " | " + tipo + " | R$ " + valor;
    }
}
