import java.time.LocalDate;
import java.util.ArrayList;

public class Obra {
    private int id;
    private String nome;
    private String endereco;
    private double orcamento;
    private LocalDate dataInicio;
    private LocalDate dataPrevisaoTermino;
    private StatusObra status;
    private Cliente cliente;
    private Engenheiro engenheiroResponsavel;
    private ArrayList<Funcionario> funcionarios;
    private ArrayList<PrestadorDeServico> prestadores;
    private ArrayList<Despesa> despesas;
    private ArrayList<Pagamento> pagamentos;

     Obra(int id, String nome, String endereco, double orcamento, LocalDate dataPrevisaoTermino, Cliente cliente, Engenheiro engenheiroResponsavel) {
        this.id = id;
        this.nome = nome;
        this.endereco = endereco;
        this.orcamento = orcamento;
        this.dataInicio = LocalDate.now();
        this.dataPrevisaoTermino = dataPrevisaoTermino;
        this.status = StatusObra.PLANEJADA;
        this.cliente = cliente;
        this.funcionarios = new ArrayList<>();
        this.prestadores = new ArrayList<>();
        this.despesas = new ArrayList<>();
        this.pagamentos = new ArrayList<>();
        setEngenheiroResponsavel(engenheiroResponsavel);
    }

    void setEngenheiroResponsavel(Engenheiro engenheiro) {
        if (engenheiro == null && !engenheiro.isAtivo()) {
            System.out.println("O engenheiro deve existir e precisa estar ativo.");
        }
        this.engenheiroResponsavel = engenheiro;
        engenheiro.atribuirObra(this);
    }

    void adicionarFuncionario(Funcionario funcionario) {
        if (!funcionario.isAtivo()) {
            System.out.println("Funcionário inativo não pode ser alocado.");
            return;
        }
        if (funcionario instanceof Pedreiro pedreiro) {
            if (!pedreiro.isDisponivelParaObra()) {
                System.out.println("O pedreiro " + pedreiro.getNome() + " já está alocado em outra obra.");
                return;
            }
            pedreiro.setDisponivelParaObra(false);
        }
        funcionarios.add(funcionario);
    }

    void removerFuncionario(Funcionario funcionario) {
        if (!funcionarios.remove(funcionario) && funcionario instanceof Pedreiro pedreiro) {
            pedreiro.setDisponivelParaObra(true);
        }
    }

    void adicionarPrestador(PrestadorDeServico prestador, int dias) {
        if (!prestador.isDisponivel()) {
            System.out.println("Prestador " + prestador.getNome() + " está indisponível.");
            return;
        }
        prestador.contratarServico(dias);
        prestadores.add(prestador);
        //PARA EU ME LEMBRAR QUANDO FOR APRESENTAR= DESPESASIZE +1 É O ID| DE SERVIÇO ATÉ GETNOME É A DESCRIÇÃO
        registrarDespesa(new Despesa(despesas.size() + 1, "Serviço: " + prestador.getEspecialidade() + " (" + prestador.getNome() + ")", prestador.calcularValor(),TipoDespesa.MAO_DE_OBRA, this));
    }

    void utilizarMaterial(Material material, int quantidade) {
        if (this.status == StatusObra.FINALIZADA) {
            System.out.println("Não é possível adicionar materiais a uma obra finalizada.");
            return;
        }
        if (!material.retirarEstoque(quantidade)) {
            return;
        }
        double custo = material.calcularValorParaQuantidade(quantidade);
        registrarDespesa(new Despesa(despesas.size() + 1, quantidade + "x " + material.getNome(), custo, TipoDespesa.MATERIAL, this));
    }

    void registrarDespesa(Despesa despesa) {
        if (this.status == StatusObra.FINALIZADA) {
            System.out.println("Obra finalizada não recebe novas despesas.");
            return;
        }
        despesas.add(despesa);
        if (calcularTotalDespesas() > orcamento) {
            System.out.println("ALERTA: A obra '" + nome + "' ultrapassou o orçamento previsto!");
        }
    }

    void registrarPagamento(Pagamento pagamento) {
        pagamentos.add(pagamento);
    }

    double calcularTotalDespesas() {
        double total = 0;
        for (Despesa d : despesas) {
            total += d.getValor();
        }
        return total;
    }

    double calcularTotalRecebido() {
        double total = 0;
        for (Pagamento p : pagamentos) {
            if (p.getStatus() == StatusPagamento.PAGO) {
                total += p.getValor();
            }
        }
        return total;
    }

    double calcularSaldoOrcamento() {
        return orcamento - calcularTotalDespesas();
    }

    void finalizarObra() {
        for (Funcionario f : funcionarios) {
            if (f instanceof Pedreiro pedreiro) {
                pedreiro.setDisponivelParaObra(true);
            }
        }
        this.status = StatusObra.FINALIZADA;
    }

    void exibirDados() {
        System.out.println("=========================================");
        System.out.println("OBRA #" + id + ": " + nome + " [" + status + "]");
        System.out.println("Cliente: " + cliente.getNome() + " | Endereço: " + endereco);
        System.out.println("Engenheiro Resp.: " + (engenheiroResponsavel != null ? engenheiroResponsavel.getNome() : "Não atribuído"));
        System.out.println("Orçamento: R$ " + orcamento + " | Gasto Atual: R$ " + calcularTotalDespesas());
        System.out.println("Saldo do Orçamento: R$ " + calcularSaldoOrcamento());
        System.out.println("Total Recebido do Cliente: R$ " + calcularTotalRecebido());
        System.out.println("Equipe Própria (" + funcionarios.size() + ") | Terceirizados (" + prestadores.size() + ")");
        System.out.println("=========================================");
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

    String getEndereco() {
        return endereco;
    }
    double getOrcamento() {
        return orcamento;
    }
    StatusObra getStatus() {
        return status;
    }
    void setStatus(StatusObra status) {
        this.status = status;
    }

    Cliente getCliente() {
        return cliente;
    }
    Engenheiro getEngenheiroResponsavel() {
        return engenheiroResponsavel;
    }
    ArrayList<Funcionario> getFuncionarios() {
        return funcionarios;
    }
    ArrayList<PrestadorDeServico> getPrestadores() {
        return prestadores;
    }
    ArrayList<Despesa> getDespesas() {
        return despesas;
    }
    ArrayList<Pagamento> getPagamentos() {
        return pagamentos;
    }
}