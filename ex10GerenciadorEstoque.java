import java.util.ArrayList;
import java.util.Scanner;

class Produto {
    int id;
    String nome;
    int quantidade;
    double preco;

    public Produto(int id, String nome, int quantidade, double preco) {
        this.id = id;
        this.nome = nome;
        this.quantidade = quantidade;
        this.preco = preco;
    }

    public void exibir() {
        System.out.println("ID: " + id);
        System.out.println("Nome: " + nome);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Preço: R$ " + preco);
        System.out.println("----------------------");
    }
}

public class ex10GerenciadorEstoque {
    static ArrayList<Produto> estoque = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static int proximoId = 1;

    public static void main(String[] args) {
        int opcao;

        do {
            System.out.println("\n=== MENU ESTOQUE ===");
            System.out.println("1 - Adicionar produto");
            System.out.println("2 - Remover produto");
            System.out.println("3 - Atualizar produto");
            System.out.println("4 - Listar produtos");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer

            switch (opcao) {
                case 1:
                    adicionarProduto();
                    break;
                case 2:
                    removerProduto();
                    break;
                case 3:
                    atualizarProduto();
                    break;
                case 4:
                    listarProdutos();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    public static void adicionarProduto() {
        System.out.print("Nome do produto: ");
        String nome = scanner.nextLine();

        System.out.print("Quantidade: ");
        int quantidade = scanner.nextInt();

        System.out.print("Preço: ");
        double preco = scanner.nextDouble();

        Produto novo = new Produto(proximoId++, nome, quantidade, preco);
        estoque.add(novo);
        System.out.println("Produto adicionado com sucesso!");
    }

    public static void removerProduto() {
        System.out.print("ID do produto para remover: ");
        int id = scanner.nextInt();

        Produto p = buscarProduto(id);
        if (p != null) {
            estoque.remove(p);
            System.out.println("Produto removido.");
        } else {
            System.out.println("Produto não encontrado.");
        }
    }

    public static void atualizarProduto() {
        System.out.print("ID do produto para atualizar: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Limpa o buffer

        Produto p = buscarProduto(id);
        if (p != null) {
            System.out.print("Novo nome: ");
            String nome = scanner.nextLine();
            System.out.print("Nova quantidade: ");
            int quantidade = scanner.nextInt();
            System.out.print("Novo preço: ");
            double preco = scanner.nextDouble();

            p.nome = nome;
            p.quantidade = quantidade;
            p.preco = preco;
            System.out.println("Produto atualizado.");
        } else {
            System.out.println("Produto não encontrado.");
        }
    }

    public static void listarProdutos() {
        if (estoque.isEmpty()) {
            System.out.println("Estoque vazio.");
        } else {
            System.out.println("\n--- Produtos no Estoque ---");
            for (Produto p : estoque) {
                p.exibir();
            }
        }
    }

    public static Produto buscarProduto(int id) {
        for (Produto p : estoque) {
            if (p.id == id) {
                return p;
            }
        }
        return null;
    }
}
