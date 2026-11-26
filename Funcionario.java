import java.time.LocalDate;

public abstract class Funcionario {
    private String nome;
    private String cpf;
    private String telefone;
    private double salario;
    private LocalDate dataContratacao;
    private boolean ativo;

    Funcionario(String nome, String cpf, String telefone, double salario) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.salario = salario;
        this.dataContratacao = LocalDate.now();
        this.ativo = true;
    }

    abstract String getCargo();

    void atualizarSalario(double novoSalario) {
        if (novoSalario <= 0) {
            System.out.println("Salario deve ser maior que 0");
            return;
        }
        this.salario = novoSalario;
    }

    void desativarFuncionario() {
        this.ativo = false;
    }

    void exibirDados() {
        System.out.println("Cargo: " + getCargo());
        System.out.println("Nome: " + nome + " | CPF: " + cpf);
        System.out.println("Telefone: " + telefone);
        System.out.println("Salário Base: R$ " + salario);
        System.out.println("Status: " + (ativo ? "Ativo" : "Inativo"));
    }

    // Getters e Setters
    String getNome() {
        return nome;
    }
    void setNome(String nome) {
        this.nome = nome;
    }

    String getCpf() {
        return cpf;
    }
    void setCpf(String cpf) {
        this.cpf = cpf;
    }

    String getTelefone() {
        return telefone;
    }
    void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    double getSalario() {
        return salario;
    }
    LocalDate getDataContratacao() {
        return dataContratacao;
    }
    boolean isAtivo() {
        return ativo;
    }
}