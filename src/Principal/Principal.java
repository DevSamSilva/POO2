package Principal;

import Informatica.Fatura;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {

        Scanner scanf = new Scanner(System.in);

        System.out.println("Digite o item:");
        String identificador = scanf.nextLine();

        System.out.println("Digite a quantidade: ");
        int quantidade = scanf.nextInt();

        System.out.println("Digite o valor do item: ");
        float preco = scanf.nextFloat();

        Fatura fatura = new Fatura(identificador, quantidade, preco);

        fatura.mostrar();
    }
}
