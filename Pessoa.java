
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List; // Otimização: Usar List em vez de ArrayList na declaração
import java.util.Objects;

public class Pessoa {

    private String cpf;
    private String no
    me;
    // Otimização: Usar a interface List para tipagem mais genérica
    private List<Veiculo> veiculos = new ArrayList<>();

    // Otimização: Encadeamento de construtores
    public Pessoa() {
        this(null, null);
    }

    public Pessoa(String cpf, String nome) {
        this.cpf = cpf;
        this.nome = nome;
        // A lista é inicializada na declaração do campo
    }

    public void adicionarVeiculo(Veiculo veiculo) {
        // Segurança: Adicionar verificação para evitar NullPointerException
        if (veiculo != null) {
            veiculos.add(veiculo);
        }
    }

    /**
     * Otimização: Uso da Stream API para busca concisa.
     */
    public Veiculo buscarVeiculo(String chassi) {
        if (chassi == null || chassi.trim().isEmpty()) {
            return null;
        }
        
        return veiculos.stream()
                       .filter(v -> v.getChassi().equals(chassi))
                       .findFirst()
                       .orElse(null);
    }

    /**
     * Correção: Uso de Iterator para remoção segura durante a iteração (melhor prática).
     * Nota: O código original usava buscarVeiculo e remove, o que é OK se não estiver iterando
     * na lista simultaneamente, mas esta versão com Iterator é a mais robusta.
     */
    public boolean removerVeiculo(String chassi) {
        Iterator<Veiculo> iterator = veiculos.iterator();
        while (iterator.hasNext()) {
            Veiculo v = iterator.next();
            if (v.getChassi().equals(chassi)) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    /**
     * Otimização: Implementação de equals e hashCode usando o CPF.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pessoa pessoa = (Pessoa) o;
        return Objects.equals(cpf, pessoa.cpf);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cpf);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        String separator = "\n-------------------------------------------------";

        sb.append(separator);
        sb.append(String.format("\nCPF: %s", (cpf != null ? cpf : "N/A")));
        sb.append(String.format("\nNome: %s", (nome != null ? nome : "N/A")));
        
        if (veiculos.isEmpty()) {
            sb.append("\nVeículos: Nenhum");
        } else {
            sb.append("\nVeículos:");
            veiculos.forEach(v -> sb.append(v.toString()));
        }
        sb.append(separator);
        return sb.toString();
    }
    
    // Getters e Setters
    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    
    // Otimização: Retorna a interface List
    public List<Veiculo> getVeiculos() {
        return veiculos;
    }
}