package org.pooexercicio1;

public class Aluno {
    String nome;
    int idade;
    double nota1;
    double nota2;
    double media;

    Aluno(String nome, int idade, double nota1, double nota2) {
        this.nome = nome;
        this.idade = idade;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    static String nomeEscola = "CE Maria Joaquina";

    public double calcularMedia(){
//        this.media = (nota1 + nota2) / 2;
//        return media;
        return media = (this.nota1 + this.nota2) / 2;
    }

    public String verificarSituacao() {
        if (media >= 7) {
            return "Aprovado";
        } else if (media >= 5) {
            return "Recuperação";
        } else {
            return "Reprovado";
        }
    }

    public void apresentarAluno() {
        String situacao = verificarSituacao();
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Escola: " + nomeEscola);
        System.out.println("Média: " + media);
        System.out.println("Situação: " + situacao);

    }
}
