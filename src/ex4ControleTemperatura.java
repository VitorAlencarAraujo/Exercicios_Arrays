import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ex4ControleTemperatura {
    static void main() {

        Scanner sc = new Scanner(System.in);

        /*Controle de temperaturas
     Solicite temperaturas em graus Celsius até o usuário digitar "sair";
     Converta as temperaturas da lista em graus Celsius para uma nova lista de temperaturas em graus Fahrenheit;
     Calcule e exiba as médias de ambas as temperaturas. */

        List<String> celsius_texto = new ArrayList<>();
        List<Double> celsius_numero = new ArrayList<>();
        List<Double> conversao = new ArrayList<>();

        while (true) {

            System.out.println("Informe um número em graus Celsis Para conversão:");
            String entrada = sc.next();

            if ("Sair".equalsIgnoreCase(entrada)) {
                break;
            }

            celsius_texto.add(entrada);
            /*System.out.println("Adicionado! Quantidade de temperaturas informadas: " + celsius_texto.size());*/

                try {
                    double numero = Double.parseDouble(entrada);
                    celsius_numero.add(numero);

                } catch(NumberFormatException e){
                    System.out.println("Erro! " + entrada + " Não pode ser convertido.");
                }

        }
        for (double valores : celsius_numero) {

            conversao.add((valores*9/5) + 32);
        }
        System.out.println("Valores convertidos para fahrenheit:");
        System.out.println(conversao);

        double somaCelsius = 0;

        for (double valor : celsius_numero) {
            somaCelsius += valor;
        }

        double mediaCelsius = 0;

        if (!celsius_numero.isEmpty()) {
            mediaCelsius = somaCelsius / celsius_numero.size();
        }

        double somaFahrenheit = 0;

        for (double valor : conversao) {
            somaFahrenheit += valor;
        }

        double mediaFahrenheit = 0;

        if (!conversao.isEmpty()) {
            mediaFahrenheit = somaFahrenheit / conversao.size();
        }

        System.out.println("\nMédia das temperaturas em Celsius: " + mediaCelsius);
        System.out.println("Média das temperaturas em Fahrenheit: " + mediaFahrenheit);
    }
}
