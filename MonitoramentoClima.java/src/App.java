import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        double temperatura;
        double contador = 0;
        double somaTemperaturas = 0;
        double menor = 0;
        double media;
        Scanner entrada = new Scanner (System.in);

        System.out.println("\n Monitoramento de Clima e Sensores\n");
        System.out.println("\n Digite a temperatura (999 para encerrar): ");
        temperatura = entrada.nextDouble();
        
        while (temperatura != 999){
            if(contador == 0){
                menor = temperatura;
            } else {
                if (temperatura < menor){
                menor = temperatura;
                }
            }

            somaTemperaturas = somaTemperaturas + temperatura;
            contador++;

            System.out.println("\n Digite a temperatura (999 para encerrar): ");
            temperatura = entrada.nextDouble();

        }

        if(contador > 0 ){
            media = somaTemperaturas / contador;
            System.out.println("Quantidade de leituras = " + contador);
            System.out.println("Menor temperatura = " + menor + " graus");
            System.out.println("Média aritmética = " + media + " graus");
        } else {
            System.out.println("\n Nenhuma temperatura foi digitada!");
        }

        entrada.close();
        
    }
}
