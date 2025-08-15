package aula06;

public class CadastroProduto {

    public static void main(String[] args) {
        Produto produto1 = new Produto(); 
        produto1.nome = "João Lucas";
        produto1.id = 25;
        produto1.valor = 1.000000;
        produto1.codigoBarras = "123123123";
        produto1.descricao = "Bixo bestão, vale a pena arriscar, orgãos bons";


        Produto produto2 = new Produto("Maria Eduarda","Adolecente, bixa sem coração, porem com orgãos bons", "11111111", 25, 80.00000 ); 
        Produto produto3 = new Produto("Alexandre","Caba Safado, n ta prestando pra nada", "22222222", 18, 50.00 );
				
        System.out.println("===== ALUNO 01 =====");
        produto1.imprimir();

        System.out.println("===== ALUNO 02 =====");
        produto2.imprimir();
        
        System.out.println("===== ALUNO 03 =====");
        produto3.imprimir();
    }
}