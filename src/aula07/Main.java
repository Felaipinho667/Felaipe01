package aula07;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        aluno1.nome = "LeBron Jamés";
        aluno1.idade = 35;

        Matricula mat = new Matricula();
        mat.status = "Matriculado";
        mat.codigo = "202300880037";
        mat.data = LocalDateTime.now();
        mat.aluno = aluno1;

        System.out.println("Dados Matricula");
        System.out.println("Aluno: " + mat.aluno.nome);
        System.out.println("idade: " + mat.aluno.idade);
        System.out.println("Matricula: " + mat.codigo);
        System.out.println("status: " + mat.status);
        System.out.println("data:" + mat.data);
    }


}
