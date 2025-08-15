package aula05;

public class App {
    
    public static void main(String[] args) {
    //chamando os metodos
    //para a criação dos objetos
    Aluno aluno1 = new Aluno();
    Aluno aluno2 = new Aluno();
    Aluno aluno3 = new Aluno();

    aluno1.id = 10;
    aluno1.nome = "Felaipe";
    aluno1.idade = 17;
    aluno1.matricula = "202310070028";

    aluno2.id = 11;
    aluno2.nome = "Lucas";
    aluno2.idade = 18;
    aluno2.matricula = "202310070027";

    aluno3.id = 12;
    aluno3.nome = "Levea";
    aluno3.idade = 17;
    aluno3.matricula = "202310070026";

    //imprimir dados
    aluno1.imprimirDados(1);
    System.out.println("\n\n");
    aluno2.imprimirDados(2);
    System.out.println("\n\n");
    aluno3.imprimirDados(3);
    System.out.println("\n\n");
}}
