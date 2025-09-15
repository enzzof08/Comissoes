package br.senai.sp.jandira.ds1t.comissoes.model;

import java.util.Scanner;

public class Vendedor {

    String nomeDoVendedor;
    double totalVendas;
    double percentualComissao;
    double valorComissao;


    public void ColetarDados() {
        Scanner leitor = new Scanner(System.in);
        System.out.println("**CALCULADORA DE COMISSÕES**");
        System.out.println("-----------------------------------------");

        // Obtendo nome do vendedor
        System.out.println("Nome do vendedor:");
        nomeDoVendedor = leitor.nextLine();

        // Obtendo o total de vendas
        System.out.println("total de vendas do(a)" + nomeDoVendedor + ":");
        totalVendas = leitor.nextDouble();

        CalcularDados();

    }
    public void CalcularDados(){
        if(totalVendas < 20000){
            percentualComissao = 5;

        } else {
            percentualComissao = 10;
        }
        valorComissao = totalVendas * percentualComissao / 100;
        exibirDados();


    }
    public void exibirDados(){
        System.out.println("----------------------------");
        System.out.println("NOME DO VENDEDOR: " + nomeDoVendedor);
        System.out.println(" TOTAL DE VENDAS R$" + totalVendas);
        System.out.println("PERCENTUAL DE COMISSÃO:" + percentualComissao + "%");
        System.out.println("VALOR DA COMISSÃO:" + valorComissao);
        System.out.println("-----------------------------");
    }


}

