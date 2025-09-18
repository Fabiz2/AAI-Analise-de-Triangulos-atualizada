package br.com.fecaf.controller.model;

import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.util.Scanner;

public class Triangulo {


    double lado1, lado2, lado3, area, perimetro;

    public void cadastroTriangulo() {

        //coloquei aqui pois so utilizo nesse metodo
        Scanner scanner = new Scanner(System.in);

        System.out.println("/*****************************/");
        System.out.println("/     Cadastro do Triangulo   /");
        System.out.println("/*****************************/");

        System.out.println("Informe o lado1: ");
        lado1 = scanner.nextDouble();

        System.out.println("Informe o lado2: ");
        lado2 = scanner.nextDouble();

        System.out.println("Informe o lado3: ");
        lado3 = scanner.nextDouble();
    }


    public void calcularPerimetro(){
        perimetro = lado1 + lado2 + lado3;

        System.out.println("Perimetro: " + perimetro);
    }


    public void calcularArea(){
        // Calculo da area usando fórmula de Heron (funciona para qualquer triangulo)
        double s = (lado1 + lado2 + lado3) /2;
        area = Math.sqrt(s*(s-lado1) * (s - lado2) * (s - lado3));

        System.out.println("A area do triangulo:" + area);
    }

    public void validarTriangulo() {
        //
        boolean valido = (lado1 + lado2 > lado3
        && lado1 + lado3 > lado2
        && lado2 + lado3 > lado1);

        if(valido) {
            System.out.println("Triangulo Válido!!");
        } else {
            System.out.println("Triangulo Invalido");
        }

    }

    public void verificarTipo() {
        if(lado1 == lado2 && lado2 == lado3) {
            System.out.println("Equilátero");
        } else if(lado1 != lado2 && lado1 != lado3 && lado2 != lado3) {
            System.out.println("Escaleno");
        } else {
            System.out.println("Isósceles");
        }
    }

    // Coloquei como boolean para utilizar essa verificação em outros metodos
    // e não repetir a logica
    public boolean isRetangulo() {

        double hipotenusa = Math.max(lado1, Math.max(lado2, lado3));
        double cateto1, cateto2;

        if(hipotenusa == lado1){
            cateto1 = lado2;
            cateto2 = lado3;
        } else if( hipotenusa == lado2){
            cateto1 = lado1;
            cateto2 = lado3;
        } else{
            cateto1 = lado1;
            cateto2 = lado2;
        }

        boolean retangulo = hipotenusa * hipotenusa == (cateto1 * cateto1 + cateto2 *cateto2);

        if(retangulo){
            System.out.println("Triangulo Retangulo!");
        } else{
            System.out.println("Não é triangulo retangulo!");
        }

        return retangulo;
    }

    public void verificar345() {
        // Chamei o 'isRetangulo' no if para não repetir toda o logica de novo
        // o único problema foi a repetição da mensagem
        if(!isRetangulo()){
            System.out.println("Não é do tipo 3-4-5");
        } else{
            System.out.println("Triangulo do tipo 3-4-5");
        }
    }

    public void exibirInformacoes(){
        System.out.println("/***********************/");
        System.out.println("/*Informações Triangulo*/");
        System.out.println("/***********************/");
        System.out.println("Lado 1: " + lado1);
        System.out.println("Lado 2: " + lado2);
        System.out.println("Lado 3: " + lado3);
        calcularPerimetro();
        calcularArea();
        System.out.print("Tipo do Triangulo: ");
        verificarTipo();
        System.out.print("Validade triangulo: ");
        validarTriangulo();
        System.out.println("Triangulo Retangulo(Padrão 3-4-5): ");
        verificar345();
    }


}
