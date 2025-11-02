package br.edu.atitus.pedro.bartz.zoo_digital.animais;

import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Nadador;

public class TartarugaMarinha extends Reptil implements Nadador {

    public TartarugaMarinha(String nome, int idade) {
        super(nome, idade, "Verde/Marrom");
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está respirando alto.");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo algas e águas-vivas.");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando graciosamente pelo oceano.");
    }
}