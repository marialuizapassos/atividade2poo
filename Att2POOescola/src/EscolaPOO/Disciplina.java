package EscolaPOO;

import java.util.HashMap;

public class Disciplina {
	
	String nome;
	Professor professor;
	int codigo;
	
	HashMap<Aluno, double[]> alunos = new HashMap<>();
	// guarda aluno + array de notas
	
	public Disciplina(String nome, Professor professor, int codigo) {
		this.nome = nome;
		this.professor = professor;
		this.codigo = codigo;
	}

	public void adicionarNota(Aluno a, double n1, double n2) {
		alunos.put(a,  new double[] {n1, n2}); //salva notas
	}
	
	public void verNotas() {
		
		for (Aluno a : alunos.keySet()) {
			double[] n = alunos.get(a);
			System.out.println(a.nome + ": " + n[0] + ", " + n[1]);
			
		}
	}
	
	public double calcularMedia(double n1, double n2) {
		return (n1 + n2) / 2; // calcula média
	}
	
	public String mostrarConceito(Double media) {
		
		if (media >= 7) return "Aprovado";
		else if (media >= 5) return "Recuperacao";
		else return "Reprovado";
	}
	
	public double[] getNotas(Aluno a) {
		return alunos.get(a); // retorna notas do aluno
	}
}
