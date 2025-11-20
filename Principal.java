
import java.util.ArrayList;
import java.util.InputMismatchException; // Para tratamento de entrada
import java.util.List;
import java.util.Scanner;

public class Principal {

    // Otimização: Usar List, adicionar 'final' e usar nomes mais descritivos
    private static final List<Pessoa> cadastroPessoas = new ArrayList<>();
    private static final Scanner ler = new Scanner(System.in); // 'ler' é mais claro que 'sc'

    public static void main(String[] args) {

        int opcao = 0; // Inicializar a opção fora do try

        do {
            try {
                System.out.println("\n*** Bem Vindo ao Sistema de Propriedade de Veículos ***");
                System.out.println("1 - Cadastrar Pessoa");
                System.out.println("2 - Associar Novo Veículo a Pessoa");
                System.out.println("3 - Listar Pessoas e Veículos");
                System.out.println("4 - Transferir Veículo");
                System.out.println("5 - Sair ");
                System.out.print("Escolha uma opção: ");

                // CORREÇÃO: Usar nextLine e tentar parsear para tratar NumberFormatException
                opcao = Integer.parseInt(ler.nextLine());

                switch (opcao) {
                    case 1:
                        cadastrarPessoa();
                        break;
                    case 2:
                        associarVeiculo();
                        break;
                    case 3:
                        listarTudo();
                        break;
                    case 4:
                        transferirVeiculo();
                        break;
                    case 5:
                        System.out.println("Obrigado por usar o sistema! Saindo...");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (NumberFormatException e) {
                // Tratamento específico para entrada não numérica
                System.out.println("❌ ERRO: Por favor, digite um número para a opção.");
                opcao = 0;
            } catch (Exception e) {
                // Tratamento de outras exceções
                System.out.println("❌ ERRO inesperado: " + e.getMessage());
                opcao = 0;
            } finally {
                // Pausa (exceto na saída)
                if (opcao != 5) {
                    System.out.println("\nPressione ENTER para continuar...");
                    ler.nextLine(); // Pausa
                }
            }

        } while (opcao != 5);

        ler.close();
    }

    /**
     * Otimização: Uso da Stream API para busca concisa.
     */
    public static Pessoa buscarPessoa(String cpf) {
        if (cpf == null || cpf.trim().isEmpty()) {
            return null;
        }

        return cadastroPessoas.stream()
                .filter(p -> p.getCpf().equals(cpf))
                .findFirst()
                .orElse(null);
    }

    public static void cadastrarPessoa() {
        System.out.print("CPF: ");
        String cpf = ler.nextLine();

        if (buscarPessoa(cpf) != null) {
            System.out.println("❌ ERRO: Pessoa com este CPF já está cadastrada!");
            return;
        }

        System.out.print("Nome: ");
        String nome = ler.nextLine();

        cadastroPessoas.add(new Pessoa(cpf, nome));
        System.out.println("✅ Pessoa cadastrada!");
    }

    public static void associarVeiculo() {
        System.out.print("Qual CPF do Proprietário?: ");
        String cpf = ler.nextLine();

        Pessoa p = buscarPessoa(cpf);

        if (p == null) {
            System.out.println("❌ ERRO: Pessoa não encontrada!");
            return;
        }

        System.out.print("Chassi: ");
        String chassi = ler.nextLine();

        // Segurança: Verifica unicidade do chassi em todo o sistema
        if (veiculoJaExiste(chassi)) {
            System.out.println("❌ ERRO: Veículo com este Chassi já está associado a alguma pessoa no sistema.");
            return;
        }

        System.out.print("Modelo: ");
        String modelo = ler.nextLine();

        System.out.print("Ano: ");
        try {
            int ano = Integer.parseInt(ler.nextLine());

            Veiculo v = new Veiculo(chassi, modelo, ano);
            p.adicionarVeiculo(v);

            System.out.println("✅ Veículo cadastrado!");
        } catch (NumberFormatException e) {
            System.out.println("❌ ERRO: O ano deve ser um número inteiro.");
        }
    }

    public static void listarTudo() {
        if (cadastroPessoas.isEmpty()) {
            System.out.println("Nenhuma pessoa cadastrada.");
            return;
        }
        for (Pessoa p : cadastroPessoas) {
            System.out.println(p.toString());
        }
    }

    public static void transferirVeiculo() {
        System.out.print("CPF Origem (Quem Vende): ");
        String cpfOrigem = ler.nextLine();

        Pessoa origem = buscarPessoa(cpfOrigem);
        if (origem == null) {
            System.out.println("❌ ERRO: Pessoa origem não encontrada!");
            return;
        }

        System.out.print("Chassi do Veículo a Transferir: ");
        String chassi = ler.nextLine();

        Veiculo v = origem.buscarVeiculo(chassi);
        if (v == null) {
            System.out.println("❌ ERRO: Veículo não encontrado na origem!");
            return;
        }

        System.out.print("CPF Destino (Quem Compra): ");
        String cpfDestino = ler.nextLine();

        Pessoa destino = buscarPessoa(cpfDestino);
        if (destino == null) {
            System.out.println("❌ ERRO: Pessoa destino não encontrada!");
            return;
        }

        if (origem.getCpf().equals(destino.getCpf())) {
            System.out.println("❌ ERRO: A origem e o destino são a mesma pessoa.");
            return;
        }

        // 1. Remove o veículo da origem (usa o método otimizado)
        origem.removerVeiculo(chassi);
        // 2. Adiciona o veículo ao destino
        destino.adicionarVeiculo(v);

        System.out.println("✅ Veículo transferido com sucesso de " + origem.getNome() + " para " + destino.getNome() + "!");
    }

    /**
     * Otimização/Segurança: Verifica se um chassi já está em uso por qualquer
     * pessoa. Uso da Stream API aninhada.
     */
    private static boolean veiculoJaExiste(String chassi) {
        return cadastroPessoas.stream()
                .anyMatch(p -> p.getVeiculos().stream()
                .anyMatch(v -> v.getChassi().equals(chassi)));
    }
}
