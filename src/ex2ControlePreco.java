import java.util.Scanner;

public class ex2ControlePreco {
    static void main() {

        /* Solicite 5 preços e:
     armazene em uma lista;
     exiba o maior preço;
     exiba o menor preço*/

        Scanner sc = new Scanner(System.in);
        double maior = Double.NEGATIVE_INFINITY;
        double menor = Double.POSITIVE_INFINITY;

        double[] preco = new double[5];
        for (int i = 0; i < preco.length; i++){

            System.out.println("Informe o valor " + (i + 1) + ":");
            preco[i] = sc.nextDouble();

            if (preco[i] > maior){
                maior = preco[i];
            }

            else {
                menor = preco[i];
            }
        }

        System.out.println("Esse é o maior: " + maior);
        System.out.println("Esse é o menor: " + menor);
    }
}
