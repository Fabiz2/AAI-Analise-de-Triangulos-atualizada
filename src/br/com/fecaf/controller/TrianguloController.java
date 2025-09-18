package br.com.fecaf.controller;

import br.com.fecaf.controller.model.Triangulo;

import java.util.Scanner;

public class TrianguloController {

    Scanner scanner = new Scanner(System.in);
    Triangulo triangulo = new Triangulo();

    public void executarMenu(){

        boolean exit = false;

        while (!exit) {
            System.out.println("/***********************/");
            System.out.println("     Escolha uma Opção   ");
            System.out.println("/***********************/");
            System.out.println("1 - Cadastro do Triangulo");
            System.out.println("2 - Calcular Perimetro   ");
            System.out.println("3 - Calcular Area        ");
            System.out.println("4 - Verificar Tipo       ");
            System.out.println("5 - Validar Triangulo    ");
            System.out.println("6 - Triangulo Retangulo  ");
            System.out.println("7 - Tipo 3-4-5           ");
            System.out.println("8 - Exibir Informações   ");
            System.out.println("9 - Sair                 ");
            System.out.println("/***********************/");
            System.out.print("Digite: ");
            int userOption = scanner.nextInt();

            switch (userOption){
                case 1:
                    triangulo.cadastroTriangulo();
                    break;
                case 2:
                    triangulo.calcularPerimetro();
                    break;
                case 3:
                    triangulo.calcularArea();
                    break;
                case 4:
                    triangulo.verificarTipo();
                    break;
                case 5:
                    triangulo.validarTriangulo();
                    break;
                case 6:
                    triangulo.isRetangulo();
                    break;
                case 7:
                    triangulo.verificar345();
                    break;

                case 8:
                    triangulo.exibirInformacoes();
                    break;
                case 9:
                    System.out.println("Saindo...");
                    exit = true;
                    break;
            }
        }
    }
}
