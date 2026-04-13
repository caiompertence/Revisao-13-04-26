import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        int idade;
        int valorIngresso = 40;
        int valorTotal;
        Scanner entrada = new Scanner (System.in);

        System.out.println("\n Bilheteria automatizada");
        System.out.println("Digite a idade do frequentador: ");
        idade = entrada.nextInt();
        
        if(idade < 12){
            valorTotal = valorIngresso / 4;
            System.out.println("O valor a ser pago é de " + valorTotal + " reais.");
        }

        if(idade > 60){
            valorTotal = valorIngresso / 2;
            System.out.println("O valor a ser pago é de " + valorTotal + " reais.");
        }

        if(idade >= 12 && idade <= 60){
            System.out.println("O valor a ser pago é igual a " + valorIngresso + " reais.");
        }
    
        entrada.close();
    }
}
