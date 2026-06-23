import java.util.HashSet;
import java.util.Set;

public class main {

    public static void main(String[] args) {

        Set<pessoa> pessoas = new HashSet<>();

        pessoas.add(new pessoa("Pedro", 18));
        pessoas.add(new pessoa("Maria", 19));
        pessoas.add(new pessoa("Ana", 22));

        pessoas.add(new pessoa("Pedro", 18));
        pessoas.add(new pessoa("Maria", 19));

        System.out.println("Quantidade de pessoas no conunto: " + pessoas.size());

        System.out.println("\n Pessoas cadastradas: ");

        for (pessoa pessoa : pessoas) {
            System.out.println(pessoa);
        }

        System.out.println("\nExplicações");
        System.out.println("O HashSet não permite elementos duplicados");
        System.out.println("Como os métodos equals() e hashCode() foram sobrescritos");
        System.out.println("Duas pessoas com o mesmo nome e idade são consideradas iguais");
        System.out.println("Por isso, os registros repetidos não foram adicionados ao conjunto");

    }
}
