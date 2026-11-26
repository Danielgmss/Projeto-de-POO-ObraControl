public class Material implements Calculavel {
    private int id;
    private String nome;
    private String descricao;
    private int quantidadeEstoque;
    private double precoUnitario;
    private String unidadeMedida;

    Material(int id, String nome, String descricao, int quantidadeEstoque, double precoUnitario, String unidadeMedida) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.quantidadeEstoque = quantidadeEstoque;
        this.precoUnitario = precoUnitario;
        this.unidadeMedida = unidadeMedida;
    }

    void adicionarEstoque(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("A quantidade tem que ser maior que 0");
            return;
        }
        this.quantidadeEstoque += quantidade;
    }

    boolean retirarEstoque(int quantidade) {
        if (quantidade < 0) {
            System.out.println("Digite um valor valido");
            return false;
        }
        if (quantidade > this.quantidadeEstoque) {
            System.out.println("quantidade do estoque é inferior ao solicitado");
            return false;
        }
        this.quantidadeEstoque -= quantidade;
        return true;
    }

    @Override
    public double calcularValor() {
        return this.quantidadeEstoque * this.precoUnitario;
    }

    double calcularValorParaQuantidade(int quantidade) {
        return quantidade * this.precoUnitario;
    }

    void exibirDados() {
        System.out.println("Material #" + id + ": " + nome + " (" + descricao + ")");
        System.out.println("Estoque: " + quantidadeEstoque + " " + unidadeMedida + " | Preço Unit.: R$ " + precoUnitario);
    }

    // Getters e Setters
    int getId() {
        return id;
    }
    String getNome() {
        return nome;
    }
    void setNome(String nome) {
        this.nome = nome;
    }

    String getDescricao() {
        return descricao;
    }
    void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }
    double getPrecoUnitario() {
        return precoUnitario;
    }
    void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    String getUnidadeMedida() {
        return unidadeMedida;
    }
    void setUnidadeMedida(String unidadeMedida) {
        this.unidadeMedida = unidadeMedida;
    }
}