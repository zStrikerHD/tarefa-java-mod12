import java.util.Arrays;
import java.util.Collection;
import java.util.Scanner;

public class Tarefa {

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o nome da pessoa: ");
        String nome = sc.nextLine();
        String[] nomes = nome.split(",");
        for(int i = 0; i< nomes.length;i++) {
            nomes[i] = nomes[i].trim();
        }
        Arrays.sort(nomes);
        System.out.println("\nNomes em ordem alfabética:");
        for(int i = 0; i <nomes.length; i++) {
            System.out.println("Posição " + i + ": " + nomes[i].trim());
        }
    }
}
