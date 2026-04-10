package EscolaPOO;

public class Main {

    public static void main(String[] args) {

        // criando escola
        Escola escola = new Escola();

        // criando alunos
        Aluno a1 = new Aluno("Maria", "001");
        Aluno a2 = new Aluno("Larissa", "002");

        // matriculando alunos
        escola.matricularAluno(a1);
        escola.matricularAluno(a2);

        // criando professor
        Professor prof = new Professor("Lucas");

        // criando disciplina
        Disciplina poo = new Disciplina("POO", prof, 10);

        // associando professor à disciplina
        prof.adicionarDisciplina(poo);

        // alunos se matriculam
        a1.realizarMatricula(poo);
        a2.realizarMatricula(poo);

        // professor adiciona notas
        prof.adicionarNota(a1, 8, 7, 10);
        prof.adicionarNota(a2, 5, 6, 10);

        // saída

        System.out.println("=== SISTEMA ESCOLAR ===");

        System.out.println("\nProfessor: " + prof.nome);
        System.out.println("Disciplina: " + poo.nome);

        // percorrendo alunos da disciplina
        for (Aluno a : poo.alunos.keySet()) {

            double[] notas = poo.getNotas(a);

            double media = poo.calcularMedia(notas[0], notas[1]); // calcula média
            String conceito = poo.mostrarConceito(media); // pega conceito

            System.out.println("\nAluno: " + a.nome);
            System.out.println("Notas: " + notas[0] + ", " + notas[1]);
            System.out.println("Média: " + media);
            System.out.println("Situação: " + conceito);
        }
    }
}

