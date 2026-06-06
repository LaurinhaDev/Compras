import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class Input{

    Scanner leitura = new Scanner(System.in);
    public double limiteCartao;
    ArrayList<Produto> listaDeProdutos = new ArrayList<>();

    public void pedirLimiteCartao(){
        System.out.println("Digite o limite do cartão ");
        limiteCartao = leitura.nextDouble();
    }

    public void loopCompra(){

        Produto produto = new Produto();

        leitura.nextLine(); //limpar o buffer

        System.out.println("Digite o nome do produto ");
        String nomeProduto = leitura.nextLine();
        produto.setNomeProduto(nomeProduto);

        System.out.println("Digite o valor do produto ");
        double valorProduto = leitura.nextDouble();
        produto.setValorProduto(valorProduto);

        if( valorProduto <= limiteCartao ){ //posso comprar
            limiteCartao -= valorProduto;
            listaDeProdutos.add(produto);
            System.out.println( "Compra realizada com sucesso!" );
            
            System.out.println( "Digite 0 para sair e 1 para continuar a comprar" );
            int numeroOperacao = leitura.nextInt();

            if( numeroOperacao == 0 ){
                finalizacaoCompras();
            }
            else{
                loopCompra();
            }
        }
        else{ //não posso comprar 
            System.out.println( "Saldo insuficiente! " );
            finalizacaoCompras();
        }
    }

    public void finalizacaoCompras(){
        System.out.println( "***************************" );
        System.out.println( "COMPRAS REALIZADAS:" );
        
        Collections.sort(listaDeProdutos);
        for( Produto prod : listaDeProdutos ){
            System.out.println( prod.getNomeProduto() + " - " + prod.getValorProduto() );
        }

        System.out.println( "*************************** \n" );
        System.out.println( "Saldo do cartão: " + limiteCartao );

        leitura.close();

        System.exit(0);
    }
}