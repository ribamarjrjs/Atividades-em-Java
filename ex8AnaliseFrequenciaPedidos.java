import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ex8AnaliseFrequenciaPedidos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> pedidos = new ArrayList<>();
        
        System.out.println("--- Análise de Frequência de Pedidos ---");
        System.out.println("Digite os códigos dos pedidos (digite 0 para parar):");
        
        int codigo;
        do {
            System.out.print("Código do pedido: ");
            codigo = scanner.nextInt();
            if (codigo != 0) {
                pedidos.add(codigo);
            }
        } while (codigo != 0);
        
        if (pedidos.isEmpty()) {
            System.out.println("Nenhum pedido foi inserido.");
        } else {
            Map<Integer, Integer> frequencia = new HashMap<>();
            
            for (Integer pedido : pedidos) {
                frequencia.put(pedido, frequencia.getOrDefault(pedido, 0) + 1);
            }
            
            int itemMaisPedido = 0;
            int maxFrequencia = 0;
            
            for (Map.Entry<Integer, Integer> entry : frequencia.entrySet()) {
                if (entry.getValue() > maxFrequencia) {
                    maxFrequencia = entry.getValue();
                    itemMaisPedido = entry.getKey();
                }
            }
            
            System.out.println("\nO item que mais se repete é o de código " + itemMaisPedido + 
                               ", com " + maxFrequencia + " ocorrências.");
        }
        
        scanner.close();
    }
}