import java.time.LocalDate;

public class Pagamento {
    private int id;
    private String descricao;
    private double valor;
    private LocalDate dataPagamento;
    private StatusPagamento status;
    private Obra obra;

    Pagamento(int id, String descricao, double valor, Obra obra) {
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
        this.status = StatusPagamento.PENDENTE;
        this.obra = obra;
    }

    void confirmarPagamento() {
        if (this.status == StatusPagamento.CANCELADO) {
            System.out.println("Não é possível confirmar um pagamento cancelado.");   
            return; 
        }
        this.status = StatusPagamento.PAGO;
        this.dataPagamento = LocalDate.now();
    }

    void cancelarPagamento() {
        if (this.status == StatusPagamento.PAGO) {
            System.out.println("Não da para cancelar pois ja foi pago");
            return;
        }
        this.status = StatusPagamento.CANCELADO;
    }

    void exibirDados() {
        System.out.println("Pagamento #" + id + " - " + descricao + " | Valor: R$ " + String.format("%.2f", valor) + " | Status: " + status);
    }

    // Getters e Setters
    int getId() { return id; }
    String getDescricao() { return descricao; }
    double getValor() { return valor; }
    LocalDate getDataPagamento() { return dataPagamento; }
    StatusPagamento getStatus() { return status; }
    Obra getObra() { return obra; }
}