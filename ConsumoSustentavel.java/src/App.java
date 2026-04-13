import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        int consumo;
        int pessoas;
        int consumoMedio;
        Scanner entrada = new Scanner (System.in);

        System.out.println("\n Gestão de consumo sustentável");
        
        System.out.println("Digite o consumo total da resiência: ");
        consumo = entrada.nextInt();

        System.out.println("Digite a quantidade de moradores: ");
        pessoas = entrada.nextInt();

        consumoMedio = consumo / pessoas;

        if (consumoMedio > 110){
            System.out.println("\n Consumo elevado, reduza o tempo de banho!");
        } else{System.out.println("\n Parabéns! Consumo consicente!");}

        entrada.close();

    }
} 
