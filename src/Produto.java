public class Produto implements Comparable<Produto>{
    private String nome;
    private double valor;

    public void setNomeProduto( String nome ){
        this.nome = nome;
    }

    public void setValorProduto( double valor ){
        this.valor = valor;
    }

    public String getNomeProduto(){
        return nome;
    }

    public double getValorProduto(){
        return valor;
    }

    @Override
    public int compareTo( Produto outroProduto ){
        return Double.compare(this.valor, outroProduto.getValorProduto());
    }

}