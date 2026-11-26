public class Pedreiro extends Funcionario {
    private String especialidade;
    private double horasExtrasTrabalhadas;
    private double valorHoraExtra;
    private boolean disponivelParaObra;

    Pedreiro(String nome, String cpf, String telefone, double salario, String especialidade, double valorHoraExtra) {
        super(nome, cpf, telefone, salario);
        this.especialidade = especialidade;
        this.valorHoraExtra = valorHoraExtra;
        this.horasExtrasTrabalhadas = 0;
        this.disponivelParaObra = true;
    }

    @Override
    String getCargo() {
        return "Pedreiro";
    }

    void registrarHoras(double horas) {
        if (horas <= 0) {
            System.out.println("Informe horas positivas");
            return;
        }
        this.horasExtrasTrabalhadas += horas;
    }

    double calcularPagamentoTotal() {
        return getSalario() + (horasExtrasTrabalhadas * valorHoraExtra);
    }

    @Override
    void exibirDados() {
        System.out.println("=== Dados do Pedreiro ===");
        super.exibirDados();
        System.out.println("Especialidade: " + especialidade);
        System.out.println("Disponível para alocação: " + (disponivelParaObra ? "Sim" : "Não (Alocado em obra)"));
        System.out.println("Pagamento Total (com horas extras): R$ " + calcularPagamentoTotal());
    }

    // Getters e Setters
    String getEspecialidade() {
        return especialidade;
    }
    void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    double getHorasTrabalhadas() {
        return horasExtrasTrabalhadas;
    }
    double getValorHoraExtra() {
        return valorHoraExtra;
    }
    void setValorHoraExtra(double valorHoraExtra) {
        this.valorHoraExtra = valorHoraExtra;
    }

    boolean isDisponivelParaObra() {
        return disponivelParaObra;
    }
    void setDisponivelParaObra(boolean disponivelParaObra) {
        this.disponivelParaObra = disponivelParaObra;
    }
}