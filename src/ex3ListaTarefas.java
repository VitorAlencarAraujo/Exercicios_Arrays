import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ex3ListaTarefas {
    static void main() {

        Scanner sc = new Scanner(System.in);

        /*Lista de tarefas
     Crie um programa que:
     permita cadastrar tarefas;
     finalize quando o usuário digitar “fim”;
     exiba todas as tarefas.*/

        List<String> lista = new ArrayList<>();
        System.out.println("Digite valores (ou 'sair' para encerrar):");

        while (true){

            String entrada = sc.next();

            if ("Sair".equalsIgnoreCase(entrada)){
                break;
            }

            lista.add(entrada);
            System.out.println("Adicionado! Quantidade de Tarefas: "+ lista.size());

        }

        System.out.println("Tarefas: ");
        for (String item : lista){
            System.out.println(item);
        }
    }
}
