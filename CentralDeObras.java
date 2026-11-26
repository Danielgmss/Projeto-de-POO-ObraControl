import java.util.ArrayList;
import java.util.List;

public class CentralDeObras {
    private List<Obra> obras;
    private List<Cliente> clientes;
    private List<Funcionario> funcionarios;
    private List<Material> materiais;
    private List<PrestadorDeServico> prestadores;

    CentralDeObras() {
        this.obras = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.funcionarios = new ArrayList<>();
        this.materiais = new ArrayList<>();
        this.prestadores = new ArrayList<>();
    }

    // Métodos de Cadastro
    void cadastrarCliente(Cliente cliente) {
        for (Cliente c : clientes) {
            if (c.getCpf().equals(cliente.getCpf())) {
                System.out.println("Cliente com CPF " + cliente.getCpf() + " já cadastrado.");
                return;
            }
        }
        clientes.add(cliente);
    }

    void cadastrarFuncionario(Funcionario funcionario) {
        for (Funcionario f : funcionarios) {
            if (f.getCpf().equals(funcionario.getCpf())) {
                System.out.println("Erro: Funcionário com CPF " + funcionario.getCpf() + " já cadastrado.");
                return;
            }
        }
        funcionarios.add(funcionario);
    }

    void cadastrarObra(Obra obra) {
        obras.add(obra);
    }

    void cadastrarMaterial(Material material) {
        materiais.add(material);
    }

    void cadastrarPrestador(PrestadorDeServico prestador) {
        prestadores.add(prestador);
    }

    // Consultas e Relatórios
    Obra buscarObraPorId(int id) {
        for (Obra o : obras) {
            if (o.getId() == id) {
                return o;
            }
        }
        return null;
    }

    void listarObrasPorStatus(StatusObra status) {
        System.out.println("\n--- Obras com status: " + status + " ---");
        for (Obra o : obras) {
            if (o.getStatus() == status) {
                System.out.println("#" + o.getId() + " - " + o.getNome() + " (Cliente: " + o.getCliente().getNome() + ")");
            }
        }
    }

    void gerarRelatorioFuncionarios() {
        System.out.println("\n=== RELATÓRIO DE EQUIPE PRÓPRIA ===");
        System.out.println("Total de funcionários cadastrados: " + funcionarios.size());
        for (Funcionario f : funcionarios) {
            System.out.println("- [" + f.getCargo() + "] " + f.getNome() + " | Ativo: " + (f.isAtivo() ? "Sim" : "Não"));
        }
    }

    void gerarRelatorioFinanceiroGeral() {
        double receitaTotal = 0;
        double despesaTotal = 0;

        for (Obra o : obras) {
            receitaTotal += o.calcularTotalRecebido();
            despesaTotal += o.calcularTotalDespesas();
        }

        System.out.println("\n=== RELATÓRIO FINANCEIRO GERAL ===");
        System.out.println("Total Recebido de Clientes: R$ " + receitaTotal);
        System.out.println("Total de Despesas nas Obras: R$ " + despesaTotal);
        System.out.println("Saldo Líquido Geral: R$ " + (receitaTotal - despesaTotal));
    }

    // Getters das listas
    List<Obra> getObras() { return obras; }
    List<Cliente> getClientes() { return clientes; }
    List<Funcionario> getFuncionarios() { return funcionarios; }
    List<Material> getMateriais() { return materiais; }
    List<PrestadorDeServico> getPrestadores() { return prestadores; }
}