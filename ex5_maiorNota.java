public class ex5_maiorNota {
    public static void main(String[] args) {
        
        Double[] notas = {7.5, 8.0, 9.0, 8.5, 10.0, 9.5, 6.5, 5.0};

        Double maiorNota = notas[0];

        for (int i = 1; i< notas.length; i++) {
            if (notas[i] > maiorNota) {
                maiorNota = notas[i];
            }
        }
        System.err.println("Maior nota da turma foi " + maiorNota);
    }
    
}
