package br.edu.atitus.pedro.bartz.zoo_digital.animais;

import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Predador;

public class Jacare extends Reptil implements Nadador, Predador {

    public Jacare(String nome, int idade) {
        super(nome, idade, "Verde Musgo"); // Cor das escamas
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está sibilando e rugindo baixo.");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo uma capivara.");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está flutuando no pântano.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está esperando em silêncio na água.");
    }
}