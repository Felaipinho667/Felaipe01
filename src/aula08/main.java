package aula08;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;

public class main {
    public static void main(String[] args) {
        Produto pro1 = new Produto();
        Produto pro2 = new Produto();
        Produto pro3 = new Produto();
        Pedido pedido = new Pedido();

        pro1.id = 99;
        pro1.nome = "Redmi note 14 4g";
        pro1.preco = 1250.00;
        
        pro2.id = 98;
        pro2.nome = "Capinha de Celular";
        pro2.preco = 12.50;

        pro3.id = 97;
        pro3.nome = "Carregador 33w";
        pro3.preco = 150.00;

        //Trabalhando com Lista
        List<Produto> cestinha = new ArrayList<>();
        cestinha.add(pro1);
        cestinha.add(pro2);
        cestinha.add(pro3);

        //Cadastrado Pedido
        pedido.id = 1;
        pedido.status = "Em andamento";
        pedido.precoTotal = 1412.50;
        pedido.data = LocalDateTime.now();
        pedido.produtos = cestinha;

        //Imprimir 
        System.out.println("###Nota fiscal###");
        System.out.println("ID"+ pedido.id);
        System.out.println("Data:" + pedido.data);
        System.out.println("Status:" + pedido.status);
        
        for(Produto p : pedido.produtos){
            System.out.println("Produto:" + p.nome);
            System.out.println("Preço:" + p.preco);
        }
    }

}
