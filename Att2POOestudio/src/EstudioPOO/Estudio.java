package EstudioPOO;

import java.util.ArrayList;

public class Estudio {

    String nome;
    ArrayList<Projeto> projetos = new ArrayList<>(); // lista de projetos

    public Estudio(String nome) {
        this.nome = nome;
    }

    // adicionar projeto já criado
    public void adicionarProjeto(Projeto p) {
        projetos.add(p);
    }

    // sobrecarga: criar e adicionar só com nome
    public void adicionarProjeto(String nome) {
        Projeto p = new Projeto(nome);
        projetos.add(p);
    }
}
