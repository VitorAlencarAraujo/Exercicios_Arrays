import java.util.Scanner;

public class ex1ListaConvidados {
    static void main() {

        /*Crie um programa que:
     Cadastre 5 convidados;
     Exiba todos os convidados;
     Informe quantos convidados existem.*/

        Scanner sc = new Scanner(System.in);
        String[] convidados = new String[5];

        for (int i = 0; i < convidados.length; i++){

            System.out.println("Convidado " + (i + 1) + ":");
            convidados[i] = sc.next();
        }

        for (int i = 0; i < convidados.length; i++){

            System.out.println(convidados[i]);
        }

        System.out.println(convidados.length);
    }
}
