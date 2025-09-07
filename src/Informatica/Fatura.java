package Informatica;

public class Fatura {
    private String identificador;
    private  int quantidade;
    private float preco;

    public String getIdentificador(){
        return identificador;
    }

    public  void setIdentificador(String identificador){
        this.identificador = identificador;
    }

    public  int getQuantidade(){
        return quantidade;
    }

    public void setQuantidade(int quantidade){
        if (quantidade < 0){
            quantidade = 0;
        } else {
            this.quantidade = quantidade;
        }

    }

    public float getPreco(){
        return  preco;
    }

    public void setPreco(float preco){
        if (preco <= 0){
            preco = 0;
        } else {
            this.preco = preco;
        }
    }

    public Fatura(String identificador, int quantidade, float preco){
        this.identificador = identificador;
        if (quantidade > 0){
            this.quantidade = quantidade;
        } else {
            this.quantidade = 0;
        }

        if (preco > 0) {
            this.preco = preco;
        } else {
            this.preco = 0;
        }
    }

    public float calculaFatura(){
        return quantidade * preco;
    }

    public  void mostrar(){
        System.out.println("\n=== Dados da Fatura ===");
        System.out.println("Item: " + getIdentificador());
        System.out.println("Quantidade: " + getQuantidade());
        System.out.println("Preço: " + getPreco());
        System.out.println("Valor fatura: " + calculaFatura());
    }


}

