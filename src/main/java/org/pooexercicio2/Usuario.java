package org.pooexercicio2;

import java.util.Scanner;

public class Usuario {
    String[] nomes;
    int[] idades;

    public Usuario(String[] nomes, int[] idades) {
        this.nomes = nomes;
        this.idades = idades;
    }

    public void cadastrarUsuarios(String[] nomes, int[] idades){
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 5; i++){
            System.out.println("Digite o nome do usuário" + (i+1) + ":");
            nomes[i] = sc.nextLine();

            System.out.println("Digite a idade do usuário" + (i+1) + ":");
            idades[i] = sc.nextInt();
            sc.nextLine();
        }
    }

    public void listarUsuarios(String[] nomes, int[] idades) {
        System.out.println("Usuários cadastrados:");

        for (int i=0; i < 5; i++){
            System.out.println(nomes[i] + " - " + idades[i] + " anos");
        }
    }
}