package br.senai.sp.jandira.comissoes.model;

import java.util.Scanner;

public class Vendedor {
    String nomeVendedor;
    double totalDeVendas;
    double percentualDaComissao;
    double valorDaComissaoEmReais;

    public void obterDados(){
        Scanner leitor = new Scanner(System.in);

        System.out.println("** Calculadora de Comissões **");
        System.out.println("------------------------------");

        // Obtendo o nome do Vendedor
        System.out.print("Qual o nome do(a) vendedor(a)? ");
        nomeVendedor = leitor.nextLine();

        // Obtendo o total de vendas do vendedor
        System.out.print("Qual o total de vendas do(a) vendedor(a) " + nomeVendedor + "? ");
        totalDeVendas = leitor.nextDouble();
        calcularComissao();

    }
    public void calcularComissao(){
        if (totalDeVendas < 20000){
            percentualDaComissao = 5;
        } else {
            percentualDaComissao = 10;
        }

        valorDaComissaoEmReais = totalDeVendas * percentualDaComissao / 100;
        exibirResultados();

    }

    public void exibirResultados(){
        System.out.println("** Resultados **");
        System.out.println("----------------");
        System.out.println("VENDEDOR(A): " + nomeVendedor);
        System.out.println("TOTAL DE VENDAS: R$" + totalDeVendas);
        System.out.println("PERCENTUAL DA COMISSSÃO: " + percentualDaComissao + "%");
        System.out.println("VALOR DA COMISSSÃO PAGA R$: " + valorDaComissaoEmReais);
        calcularOutraComissao();
    }

    public void calcularOutraComissao(){
        System.out.println("Você deseja calcular a comissão de outro vendedor?");
        System.out.println("Digite 1 para ''SIM'' ou 2 para ''NÃO''.");
        Scanner leitor = new Scanner(System.in);
        int opcao = leitor.nextInt();

        if (opcao == 1){
            obterDados();
        } else if (opcao == 2) {
            System.out.println("Encerrando a aplicação...");
        }
        else {
            System.out.println("Opção Inválida");
            calcularOutraComissao();
        }

    }
}
