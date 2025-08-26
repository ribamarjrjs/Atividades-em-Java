import java.util.ArrayList;
import java.util.Scanner;

// Definição da classe Pessoa
class Pessoa {
    String nome;
    int idade;
    String endereco;

    public Pessoa(String nome, int idade, String endereco) {
        this.nome = nome;
        this.idade = idade;
        this.endereco = endereco;
    }

    public void exibirDetalhes() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Endereço: " + endereco);
    }
}

public class ex9CadastroClientes {
    public static void main(String[] args) {
        ArrayList<Pessoa> clientes = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int opcao;
        
        do {
            System.out.println("\n--- Cadastro de Clientes ---");
            System.out.println("1. Adicionar cliente");
            System.out.println("2. Listar clientes");
            System.out.println("3. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Consumir a quebra de linha

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Digite a idade: ");
                    int idade = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Digite o endereço: ");
                    String endereco = scanner.nextLine();
                    
                    Pessoa novoCliente = new Pessoa(nome, idade, endereco);
                    clientes.add(novoCliente);
                    System.out.println("Cliente " + nome + " adicionado com sucesso.");
                    break;
                case 2:
                    if (clientes.isEmpty()) {
                        System.out.println("Nenhum cliente cadastrado.");
                    } else {
                        System.out.println("\n--- Lista de Clientes ---");
                        for (Pessoa cliente : clientes) {
                            cliente.exibirDetalhes();
                            System.out.println("--------------------");
                        }
                    }
                    break;
                case 3:
                    System.out.println("Encerrando o programa...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 3);
        
        scanner.close();
    }
}