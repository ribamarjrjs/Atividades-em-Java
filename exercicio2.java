import java.util.Scanner;
public class exercicio2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o codigo do produto: ");
        int CodigoProduto = scanner.nextInt();

        if (CodigoProduto % 2 == 0){
            System.out.println("O codigo do Produto é PAR.");
        }
        else {
            System.out.println("O codigo do Produto é IMPAR.");
        }
        scanner.close();

    }
    
}
