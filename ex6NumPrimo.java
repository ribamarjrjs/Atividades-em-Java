public class ex6NumPrimo {
    public static void main(String[] args) {
        System.out.println("Números primos de 1 a 100:");

        for (int numero = 2; numero <= 100; numero++) {
            if (ehPrimo(numero)) {
                System.out.print(numero + " ");
            }
        }
    }

    // Função que verifica se um número é primo
    public static boolean ehPrimo(int num) {
        if (num <= 1) return false;

        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false; // Não é primo
            }
        }

        return true; // É primo
    }
}
