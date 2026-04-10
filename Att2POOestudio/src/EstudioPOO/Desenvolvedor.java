package EstudioPOO;

public class Desenvolvedor {

    String nome;
    String cargo;
    int anosExperiencia;

    static int total = 0; // variável estática: conta quantos devs foram criados

    public Desenvolvedor(String nome, String cargo, int anosExperiencia) {
        this.nome = nome;
        this.cargo = cargo;
        this.anosExperiencia = anosExperiencia;
        total++; // sempre que cria um dev, soma +1
    }

    public static int getTotal() {
        return total; // retorna o total de desenvolvedores
    }
}
