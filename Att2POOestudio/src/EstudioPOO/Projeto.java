package EstudioPOO;

import java.util.ArrayList;

public class Projeto {

    String nome;
    ArrayList<Desenvolvedor> devs = new ArrayList<>(); // lista de desenvolvedores

    public Projeto(String nome) {
        this.nome = nome;
    }

    // adicionar desenvolvedor já existente
    public void adicionarDev(Desenvolvedor d) {
        devs.add(d);
    }

    // sobrecarga: criar e adicionar passando dados
    public void adicionarDev(String nome, String cargo, int anos) {
        Desenvolvedor d = new Desenvolvedor(nome, cargo, anos);
        devs.add(d);
    }

    // sobrecarga: adicionar vários devs de uma vez
    public void adicionarDev(ArrayList<Desenvolvedor> lista) {
        devs.addAll(lista);
    }
}
