package EscolaPOO;

import java.util.ArrayList;

public class Professor {
	
	String nome;
	ArrayList<Disciplina> disciplinas = new ArrayList<>();
	
	public Professor(String nome) {
		this.nome = nome;
	}

	public void adicionarDisciplina(Disciplina d) {
		disciplinas.add(d); // associa disciplina ao professor
	}
	
	public void visualizarNotasAlunos() {
		
		for (Disciplina d : disciplinas) {
			d.verNotas(); // mostra nota de cada disciplina
		}
	}
	
	public void visualizarAluno(String nome, Aluno a) {
		a.visualizarHistorico(); // mostra histórico do aluno
	}
	
	public void adicionarNota(Aluno a, double n1, double n2, int cod) {
		
		for (Disciplina d : disciplinas) {
			if (d.codigo == cod) {
				d.adicionarNota(a, n1, n2); // adiciona notas na disciplina certa 
			}
		}
	}
}
