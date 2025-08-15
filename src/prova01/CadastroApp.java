package prova01;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CadastroApp {
    public static void main(String[] args) {
        Transacao t1 = new Transacao(001, "Deposito", 1500, LocalDateTime.now(), "Sucesso!");
        Transacao t2 = new Transacao(002, "Saque", 1000, LocalDateTime.now(), "Sucesso!");
        Transacao t3 = new Transacao();
        t3.id = 003;
        t3.tipo = "Saque";
        t3.valor = 700;
        t3.dataHora = LocalDateTime.now();
        t3.status = "Falha!";

        List<Transacao> listaTransacoes = new ArrayList<>();
        listaTransacoes.add(t1);
        listaTransacoes.add(t2);
        listaTransacoes.add(t3);

        ContaBancaria contaBancaria = new ContaBancaria(0013, "Felipe", "66785", "76", 1500, 10000, "Corrente", listaTransacoes);
        System.out.println("\n\n----------CONTA BANCÁRIA------------\n");
        System.out.println("ID: " + contaBancaria.id);
        System.out.println("Titular: " + contaBancaria.titular);
        System.out.println("Número: " + contaBancaria.numero);
        System.out.println("Agência: " + contaBancaria.agencia);
        System.out.println("Saldo: " + contaBancaria.saldo);
        System.out.println("Limite: " + contaBancaria.limite);
        System.out.println("Tipo: " + contaBancaria.tipo);
        System.out.println("\n\n------------TRANSAÇÕES DA CONTA-------------\n");
        
        for (Transacao transacao : contaBancaria.transacoes){
            
            System.out.println("\nID: " + transacao.id );
            System.out.println("Tipo: " + transacao.tipo);
            System.out.println("Valor: " + transacao.valor);
            System.out.println("Data da Transação: " + transacao.dataHora);
            System.out.println("Status: " + transacao.status);

        }








    }
}
