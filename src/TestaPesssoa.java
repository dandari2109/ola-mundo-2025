public class TestaPesssoa {
    public static void main(String[] args) {
        // Classe objeto = new Classe ()
        // A linha abaixo cria (instancia) o objeto Zé
        Pessoa ze = new Pessoa();

        System.out.println(ze.nome);
        System.out.println(ze.idade);

        ze.nome = "Zé da Silva";
        ze.idade = 30;
        System.out.println(ze.nome);
        System.out.println(ze.idade);

        // Cria um objeto 'dandari', preenche os atributos
        // e os imprime
        Pessoa dandari = new Pessoa();
        dandari.nome = "Dandari Rossi";
        dandari.idade = 36;
        System.out.println(dandari.nome);
        System.out.println(dandari.idade);

    }

}
