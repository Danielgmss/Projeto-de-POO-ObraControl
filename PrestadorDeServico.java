public class PrestadorDeServico implements Calculavel {
    private String nome;
    private String cpfCnpj;
    private String telefone;
    private String especialidade;
    private double valorDiaria;
    private int diasContratados;
    private boolean disponivel;

    PrestadorDeServico(String nome, String cpfCnpj, String telefone, String especialidade, double valorDiaria) {
        this.nome = nome;
        this.cpfCnpj = cpfCnpj;
        this.telefone = telefone;
        this.especialidade = especialidade;
        this.valorDiaria = valorDiaria;
        this.diasContratados = 0;
        this.disponivel = true;
    }

    void contratarServico(int dias) {
        if (!disponivel) {
            System.out.println("Não esta disponivel");
            return;
        }
        if (dias <= 0) {
        System.out.println("Os dias tem que ser positivos");
        return;
        }
        diasContratados = dias;
    }

    @Override
    public double calcularValor() {
        return this.valorDiaria * this.diasContratados;
    }

    void exibirDados() {
        System.out.println("=== Prestador Terceirizado ===");
        System.out.println("Nome: " + nome + " | CPF/CNPJ: " + cpfCnpj);
        System.out.println("Especialidade: " + especialidade + " | Contato: " + telefone);
        System.out.println("Diária: R$ " + valorDiaria + " | Disponível: " + (disponivel ? "Sim" : "Não"));
    }

    // Getters e Setters
    String getNome() {
        return nome;
    }
    void setNome(String nome) {
        this.nome = nome;
    }

    String getCpfCnpj() {
        return cpfCnpj;
    }
    String getTelefone() {
        return telefone;
    }
    void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    String getEspecialidade() {
        return especialidade;
    }
    double getValorDiaria() {
        return valorDiaria;
    }
    void setValorDiaria(double valorDiaria) {
        this.valorDiaria = valorDiaria;
    }

    int getDiasContratados() {
        return diasContratados;
    }
    boolean isDisponivel() {
        return disponivel;
    }
    void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
}