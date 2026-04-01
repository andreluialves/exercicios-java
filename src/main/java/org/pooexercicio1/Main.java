package org.pooexercicio1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //        Aluno aluno1 = new Aluno("Tarsila", 18, 9, 6 );
        //        System.out.println(aluno1.calcularMedia());
        //        System.out.println(aluno1.verificarSituacao());
        //        aluno1.apresentarAluno();

        //        Criar um array para armazenar 3 alunos
        //        Ler os dados com Scanner
        //        Criar objetos
        //        Armazenar no array
        //        Exibir os dados de todos os alunos

        Aluno[] grupoDeAlunos; // array
        Scanner sc = new Scanner(System.in); // scanner

        System.out.println("Digite o nome do primeiro aluno:");
        String aluno1 = sc.next();

        System.out.println("Digite a idade dele:");
        int idade1 = sc.nextInt();

        System.out.println("Digite a primeira nota dele:");
        double nota1Aluno = sc.nextDouble();

        System.out.println("Digite a segunda nota dele:");
        double nota2Aluno = sc.nextDouble();

        System.out.println("Digite a situação dele:");
        double situacao2 = sc.nextDouble();

//        Aluno primeirAluno = new Aluno(aluno1, idade1...)

        grupoDeAlunos = new Aluno[3];
    }
}