import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class TarefaPartDois {
    public static void main(String args[]){
        List<Pessoa> lista = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite os dados das pessoas (nome,gênero) separados por vírgula:");
        String entrada = sc.nextLine();
        String[] dadosPessoas = entrada.split(";");
        for(String dado : dadosPessoas) {
            String[] pessoasDados = dado.split(",");
            String nome = pessoasDados[0].trim();
            String genero = pessoasDados[1].trim();
            lista.add(new Pessoa(nome, genero));
        }

        List<Pessoa> mulheres = lista.stream().filter(p -> p.getGenero().equalsIgnoreCase("F")).collect(Collectors.toList());
        List<Pessoa> homens = lista.stream().filter(p -> p.getGenero().equalsIgnoreCase("M")).collect(Collectors.toList());

        System.out.println("Lista de Mulheres:");
        mulheres.forEach(m -> System.out.println("- " + m.getNome()));

        System.out.println("\nLista de Homens:");
        homens.forEach(h -> System.out.println("- " + h.getNome()));

    }
}
