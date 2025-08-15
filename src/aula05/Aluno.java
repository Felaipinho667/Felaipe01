package aula05;
//Classe DNA
//Objtivo: Definir a estrutura
public class Aluno {
    public int id;
    public String nome;
    public String matricula;
    public int idade; 

    //declarando expelicitamente o metodo construtuor vazio
    //Além de criar objeto, executa o código contido no bloco
    public Aluno(){
        System.out.println("Chamou o Construtor vazio");
    }


    public Aluno(String nome){

        this.nome = nome;
    }

    public Aluno(int id, String nome, String matricula, int idade){

    this.id = id;
    this.nome = nome;
    this.matricula = matricula;
    this.idade = idade;
    }
    //assinatura:
    //proteção + retorno + nome + parâmetros
    public void imprimirDados(){
        System.out.println("Aluno1: " + nome);
        System.out.println("ID: " + id);
        System.out.println("Idade: " + idade);
        System.out.println("Matricula: " + matricula);

    }
    //Sobrecarga de métodos = repetição da mesma assiatura
    //mudando somente o parâmetro
    public void imprimirDados(int ordem){
        System.out.println("Aluno" + ordem);
        imprimirDados();
         
    }

}


