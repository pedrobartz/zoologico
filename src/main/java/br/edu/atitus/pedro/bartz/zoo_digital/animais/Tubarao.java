package br.edu.atitus.pedro.bartz.zoo_digital.animais;

import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Predador;

public class Tubarao extends Peixe implements Nadador, Predador {

    public Tubarao(String nome, int idade) {
        super(nome, idade, "Salgada"); // Água Salgada
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " não emite som audível.");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo focas.");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está patrulhando o oceano.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está atacando ferozmente.");
    }
}