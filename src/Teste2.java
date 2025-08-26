import br.fiap.model.Aluno;

import java.util.HashSet;
import java.util.Set;

public class Teste2 {
    public static void main(String[] args) {
        Set<Aluno> lista = new HashSet<>();
        lista.add(new Aluno(1,"ZA","SI"));
        lista.add(new Aluno(9,"ZA","SI"));
        lista.add(new Aluno(8,"AZ","SI"));
        lista.add(new Aluno(7,"ATR","ADM"));
        lista.add(new Aluno(2,"BAN","ADM"));
        lista.add(new Aluno(3,"CYU","Eventos"));
        lista.add(new Aluno(4,"LPO","ADS"));
        lista.add(new Aluno(5,"ERS","Humanas"));
        lista.add(new Aluno(6,"OAB","Humanas"));

        lista.forEach(a -> {
            System.out.println(a);
        });
    }
}
