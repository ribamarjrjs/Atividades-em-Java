import java.util.ArrayList;
import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> listaEspera = new ArrayList<>();

        int opcao;
        do {
            // Menu
            System.out.println("\n=== Lista de Espera do Restaurante ===");
            System.out.println("1 - Adicionar cliente");
            System.out.println("2 - Remover cliente");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer

            switch (opcao) {
                case 1:
                    System.out.print("Nome do cliente a adicionar: ");
                    String nomeAdd = scanner.nextLine();
                    listaEspera.add(nomeAdd);
                    System.out.println("Cliente adicionado!");
                    break;

                case 2:
                    System.out.print("Nome do cliente a remover: ");
                    String nomeRemove = scanner.nextLine();
                    if (listaEspera.remove(nomeRemove)) {
                        System.out.println("Cliente removido!");
                    } else {
                        System.out.println("Cliente não encontrado na lista.");
                    }
                    break;

                case 3:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

            // Mostrar lista atualizada
            System.out.println("\nLista de espera atual:");
            if (listaEspera.isEmpty()) {
                System.out.println("Nenhum cliente na fila.");
            } else {
                for (int i = 0; i < listaEspera.size(); i++) {
                    System.out.println((i + 1) + ". " + listaEspera.get(i));
                }
            }

        } while (opcao != 3);

        scanner.close();
    }
}
