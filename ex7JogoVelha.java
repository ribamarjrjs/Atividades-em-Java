import java.util.Scanner;

public class ex7JogoVelha {
    public static void main(String[] args) {
        char[][] tabuleiro = {
            {'1', '2', '3'},
            {'4', '5', '6'},
            {'7', '8', '9'}
        };

        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite uma posição (1 a 9): ");
        int posicao = scanner.nextInt();

        // Exemplo: trocar o número pela letra X
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tabuleiro[i][j] == (char)(posicao + '0')) {
                    tabuleiro[i][j] = 'X';
                }
            }
        }

        // Mostra o tabuleiro
        for (int i = 0; i < 3; i++) {
            System.out.println(" " + tabuleiro[i][0] + " | " + tabuleiro[i][1] + " | " + tabuleiro[i][2]);
            if (i < 2) System.out.println("---|---|---");
        }

        scanner.close();
    }
}
