package EstudioPOO;

public class Main {

    public static void main(String[] args) {

        // criando o estúdio
        Estudio estudio = new Estudio("Game Studio");

        // criando projetos
        Projeto p1 = new Projeto("RPG");
        Projeto p2 = new Projeto("Terror");

        // criando desenvolvedores
        Desenvolvedor d1 = new Desenvolvedor("Ana", "Programadora", 3);
        Desenvolvedor d2 = new Desenvolvedor("Carlos", "Designer", 5);

        // adicionando devs aos projetos
        p1.adicionarDev(d1); // dev já criado
        p1.adicionarDev("Lucas", "Tester", 2); // usando sobrecarga

        p2.adicionarDev(d2);

        // adicionando projetos ao estúdio
        estudio.adicionarProjeto(p1);
        estudio.adicionarProjeto(p2);

        // ---- SAÍDA ----
        System.out.println("Estúdio: " + estudio.nome);

        System.out.println("\nProjetos:");
        for (Projeto p : estudio.projetos) {

            System.out.println("- " + p.nome);

            System.out.println("  Desenvolvedores:");
            for (Desenvolvedor d : p.devs) {
                System.out.println("   * " + d.nome + " - " + d.cargo);
            }
        }

        // mostrando total de devs (atributo estático)
        System.out.println("\nTotal de desenvolvedores: " + Desenvolvedor.getTotal());
    }
}

