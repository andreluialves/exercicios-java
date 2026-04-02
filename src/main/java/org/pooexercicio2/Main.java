package org.pooexercicio2;

public class Main {
    public static void main(String[] args) {
        String[] nomes = new String[5];
        int[] idades = new int[5];

        Usuario usuario = new Usuario(nomes, idades);

        usuario.cadastrarUsuarios(nomes, idades);
        usuario.listarUsuarios(nomes, idades);
    }
}
