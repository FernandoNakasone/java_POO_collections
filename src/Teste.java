import br.fiap.model.Aluno;

import java.util.*;

public class Teste {
    public static void main(String[] args) {
        List<Aluno> lista = new ArrayList<>();
        lista.add(new Aluno(1,"Z","SI"));
        lista.add(new Aluno(8,"A","SI"));
        lista.add(new Aluno(7,"A","ADM"));
        lista.add(new Aluno(2,"B","ADM"));
        lista.add(new Aluno(3,"C","Eventos"));
        lista.add(new Aluno(4,"L","ADS"));
        lista.add(new Aluno(5,"E","Humanas"));
        lista.add(new Aluno(6,"O","Humanas"));

        lista.forEach(a -> {
            System.out.println(a);
        });

        System.out.println("----------------------------");

        lista.sort(Comparator.comparing(Aluno :: getNome));

        lista.forEach(a -> {
            System.out.println(a);
        });

        lista.sort(Comparator.comparing(Aluno :: getCurso));

        System.out.println("----------------------------");

        lista.forEach(a -> {
            System.out.println(a);
        });

        System.out.println("----------------------------");

        lista.sort(Comparator.comparing(Aluno :: getNome).reversed());

        lista.forEach(a -> {
            System.out.println(a);
        });

        System.out.println("----------------------------");

        lista.sort(Comparator.comparing(Aluno :: getNome).thenComparing((Aluno::getRm)));

        lista.forEach(a -> {
            System.out.println(a);
        });

        System.out.println("----------------------------");

        lista.sort(Comparator.comparing(Aluno :: getCurso).thenComparing((Aluno::getNome)));

        lista.forEach(a -> {
            System.out.println(a);
        });
    }
}
