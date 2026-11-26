import java.time.LocalDate;

public class Despesa {
    private int id;
    private String descricao;
    private double valor;
    private LocalDate data;
    private TipoDespesa tipo;
    private Obra obra;

    Despesa(int id, String descricao, double valor, TipoDespesa tipo, Obra obra) {
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
        this.data = LocalDate.now();
        this.tipo = tipo;
        this.obra = obra;
    }

    void exibirDados() {
        System.out.println("Despesa #" + id + " [" + tipo + "] - " + descricao + ": R$ " + valor + " (" + data + ")");
    }

    // Getters e Setters
    int getId() {
        return id;
    }
    String getDescricao() {
        return descricao;
    }
    void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    double getValor() {
        return valor;
    }
    void setValor(double valor) {
        this.valor = valor;
    }

    LocalDate getData() {
        return data;
    }
    TipoDespesa getTipo() {
        return tipo;
    }
    void setTipo(TipoDespesa tipo) {
        this.tipo = tipo;
    }

    Obra getObra() {
        return obra;
    }
}