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
        while (true) {

            String entrada = sc.next();

            if ("Sair".equalsIgnoreCase(entrada)) {
                break;
            }

            celsius_texto.add(entrada);
            System.out.println("Adicionado! Quantidade de temperaturas informadas: " + celsius_texto.size());

            for (int i = 0; i < celsius_texto.size(); i++) {

                try {

                    double celsius_numero = Double.parseDouble(celsius_texto);
                } catch (NumberFormatException e) {

                }

            }
        }
    }
}
