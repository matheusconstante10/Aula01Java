package org.example;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
//        String[] nomes = { "William", "Alan", "Andrés", "Rogério", "Roger" };
//        String[] sobrenomes = { "Matheus", "Patrick", "Rodrigues", "Machado", "Paulo"};
//        String[] clubes = {"Internacional", "Criciúma", "Racing", "PSG", "Juventus"};
//        String[] posicoes = {"Goleiro", "Zagueiro", "Lateral", "Meia", "Atacante"};

        Random random = new Random();

//        Integer indiceNome = random.nextInt(nomes.length);
//        Integer indiceSobrenome = random.nextInt(nomes.length);
//        Integer indiceClube = random.nextInt(nomes.length);
//        Integer indicePosicao = random.nextInt(nomes.length);

        Jogador neymar = new Jogador(
                "Neymar",
                "Junior",
                "Santos",
                "Atacante",
                (short) 33
        );

//        String nome = nomes[indicePosicao];
//        String sobrenome = sobrenomes[indiceSobrenome];
//        String clube = clubes[indiceClube];
//        String posicao = posicoes[indicePosicao];
//        Short idade = (short) random.nextInt(18,35);

        System.out.println(neymar.nome + " " + neymar.sobrenome + " é um futebolista brasileiro de " + neymar.idade + " anos, que atua como " + neymar.posicao + ". Atualmente defende o(a) " + neymar.clube);
    }


    public static void exercicio1Lista2(){
        String caracteres = { "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890"

        }


    }
}