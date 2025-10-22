import java.util.*;
import java.util.stream.Collectors;

class Pessoa {
    private String nome;
    private String sexo;

    public Pessoa(String nome, String sexo) {
        this.nome = nome;
        this.sexo = sexo;
    }

    public String getNome() {
        return nome;
    }

    public String getSexo() {
        return sexo;
    }

    @Override
    public String toString() {
        return nome + " - " + sexo;
    }
}

public class App {
    public static void main(String[] args) {

        List<Pessoa> pessoas = Arrays.asList(
            new Pessoa("Rodrigo", "Masculino"),
            new Pessoa("Ana", "Feminino"),
            new Pessoa("Lucas", "Masculino"),
            new Pessoa("Mariana", "Feminino"),
            new Pessoa("Pedro", "Masculino"),
            new Pessoa("Carla", "Feminino"),
            new Pessoa("João", "Masculino"),
            new Pessoa("Fernanda", "Feminino"),
            new Pessoa("Thiago", "Masculino"),
            new Pessoa("Juliana", "Feminino"),
            new Pessoa("Rafael", "Masculino"),
            new Pessoa("Camila", "Feminino"),
            new Pessoa("Bruno", "Masculino"),
            new Pessoa("Larissa", "Feminino"),
            new Pessoa("Felipe", "Masculino"),
            new Pessoa("Patrícia", "Feminino"),
            new Pessoa("André", "Masculino"),
            new Pessoa("Isabela", "Feminino"),
            new Pessoa("Gustavo", "Masculino"),
            new Pessoa("Luiza", "Feminino")
        );

        List<Pessoa> listaFeminino = pessoas.stream()
            .filter(p -> p.getSexo().equalsIgnoreCase("Feminino"))
            .collect(Collectors.toList());

        System.out.println("Lista de pessoas do sexo feminino:");
        listaFeminino.forEach(p -> System.out.println(p.getNome()));
    }
}

