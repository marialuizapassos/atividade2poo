package EscolaPOO;

import java.util.ArrayList;

public class Aluno {

    String nome;
    String matricula;
    ArrayList<Disciplina> disciplinas = new ArrayList<>(); // lista de disciplinas

    public Aluno(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }

    public void realizarMatricula(Disciplina d) {

        if (disciplinas.size() < 6) { // limite de 6 disciplinas
            disciplinas.add(d);
            d.alunos.put(this, new double[2]); // cria espaço para 2 notas
        } else {
            System.out.println("Limite atingido");
        }
    }

    public void visualizarHistorico() {

        for (Disciplina d : disciplinas) {
            double[] notas = d.getNotas(this);
            System.out.println(d.nome + ": " + notas[0] + ", " + notas[1]);
        }
    }

    public void visualizarNotaDisciplina(String nome) {

        for (Disciplina d : disciplinas) {
            if (d.nome.equals(nome)) {
                double[] notas = d.getNotas(this);
                System.out.println(notas[0] + ", " + notas[1]);
            }
        }
    }

    public void visualizarNotaDisciplina(int codigo) {

        for (Disciplina d : disciplinas) {
            if (d.codigo == codigo) {
                double[] notas = d.getNotas(this);
                System.out.println(notas[0] + ", " + notas[1]);
            }
        }
    }
}
