import java.util.Scanner; 

public class App {
    public static void main(String[] args) throws Exception {
        int notas;
        int contadorPecas = 0;
        int contadorDefeitos = 0;
        double contadorAprovada = 0;
        double porcentagem;
        int totalLote = 15;
        Scanner entrada = new Scanner (System.in);

        System.out.println("\n Controle de qualidade de Linha de Produção");
        
        while (contadorPecas < totalLote){
            System.out.println("\n Digite a nota da peça numero " + (contadorPecas+1) + ":");
            notas = entrada.nextInt();
            contadorPecas++;
            
            if(notas < 70){
                contadorDefeitos++;
            } else {
                contadorAprovada++;
            }
        }

            System.out.println("Total de peças aprovadas = " + contadorAprovada);
            System.out.println("Total de peças defeituosas = " + contadorDefeitos);
            porcentagem = contadorAprovada / totalLote * 100;
            System.out.println("Aprovacao do lote = " + porcentagem + "%");
            
        entrada.close();

    }
}
