package aula06;

public class Produto {
   

public int id;
public String nome;
public String codigoBarras  ;
public String descricao;
public Double valor;

public Produto(){

    
}

// MÉTODOS / FUNÇÕES
public Produto(String nome,String descricao, String codigoBarras, int id, Double valor){
        this.nome = nome;
        this.id = id;
        this.codigoBarras = codigoBarras;
        this.valor = valor;
        this.descricao = descricao;
}

public void imprimir(){
        System.out.println("Nome: " + this.nome);
    System.out.println("Id: " + this.id);
    System.out.println("Codigo de Barras: " + this.codigoBarras);
    System.out.println("Valor" + this.valor);
    System.out.println("Descrição" + this.descricao);
}

}