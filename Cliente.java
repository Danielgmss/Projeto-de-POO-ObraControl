public class Cliente {
    private String nome;
    private String cpf;
    private String telefone;
    private String email;
    private String endereco;

    Cliente(String nome, String cpf, String telefone, String email, String endereco) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.email = email;
        this.endereco = endereco;
    }

    void atualizarTelefone(String novoTelefone) {
        if (novoTelefone == null) {
            System.out.println("Numero não pode estar vazio");
            return;
        }
        if (novoTelefone.equals(this.telefone)) {
            System.out.println("O numero não poder ser igual ao antigo");
            return;
        }
        this.telefone = novoTelefone;
    }

    void atualizarEndereco(String novoEndereco) {
        if (novoEndereco == null) {
            System.out.println("Endereço não pode estar vazio");
            return;
        }
        this.endereco = novoEndereco;
    }

    void exibirDados() {
        System.out.println("=== Dados do Cliente ===");
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Telefone: " + telefone);
        System.out.println("E-mail: " + email);
        System.out.println("Endereço: " + endereco);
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

    String getEmail() {
        return email;
    }
    void setEmail(String email) {
        this.email = email;
    }

    String getEndereco() {
        return endereco;
    }
    void setEndereco(String endereco) {
        this.endereco = endereco;
    }
}