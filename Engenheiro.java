import java.util.ArrayList;
import java.util.List;

public class Engenheiro extends Funcionario {
    private String crea;
    private String especialidade;
    private ArrayList<Obra> obrasResponsaveis;

    Engenheiro(String nome, String cpf, String telefone, double salario, String crea, String especialidade) {
        super(nome, cpf, telefone, salario);
        this.crea = crea;
        this.especialidade = especialidade;
        this.obrasResponsaveis = new ArrayList<>();
    }

    @Override
    String getCargo() {
        return "Engenheiro";
    }

    void atribuirObra(Obra obra) {
        if (obrasResponsaveis.contains(obra)) {
            System.out.println("O engenheiro ja possui essa obra");
            return;
        }
        obrasResponsaveis.add(obra);
    }

    void removerObra(Obra obra) {
        obrasResponsaveis.remove(obra);
    }

    void listarObras() {
        System.out.println("Obras sob responsabilidade de " + getNome() + ":");
        for (Obra o : obrasResponsaveis) {
            System.out.println(o.getNome() + " (" + o.getStatus() + ")");
        }
    }

    @Override
    void exibirDados() {
        System.out.println("=== Dados do Engenheiro ===");
        super.exibirDados();
        System.out.println("CREA: " + crea + " | Especialidade: " + especialidade);
        System.out.println("Total de obras supervisionadas: " + obrasResponsaveis.size());
    }

    // Getters e Setters
    String getCrea() {
        return crea;
    }
    void setCrea(String crea) {
        this.crea = crea;
    }

    String getEspecialidade() {
        return especialidade;
    }
    void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    List<Obra> getObrasResponsaveis() {
        return obrasResponsaveis;
    }
}