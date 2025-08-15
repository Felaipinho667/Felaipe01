package aula04;

import java.util.Scanner;

public class Exemplo06 {
    public static void main(String[]args){

        Scanner keyboard = new Scanner(System.in );
        System.out.print("Bom dia usuário, digite um valor para exibir a tabuada (de 1 a 10): " );
        int valor = keyboard.nextInt();
        
        
        //inputs para repetição(for/while):
        //valor inicial
        //condição de parada 
        //incremento (variavel)
        
        int i = 1;
        while(i <= 10 ){
            System.out.println(valor + "X"+ i + "=" + (i*valor));
            i = i + 1;
        }



    }
    









}
