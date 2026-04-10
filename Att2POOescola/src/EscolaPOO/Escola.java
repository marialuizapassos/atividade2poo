package EscolaPOO;

import java.util.HashMap;

public class Escola {

	HashMap<String, Aluno> alunos = new HashMap<>();
		// HashMap: guarda matrícula (chave) + objeto aluno (valor)
	
	public void matricularAluno(Aluno a) {
		
		if (alunos.containsKey(a.matricula)) {
			System.out.println("Aluno ja matriculado");
		} else {
			alunos.put(a.matricula, a); // adiciona no sistema
		}
	}
}
