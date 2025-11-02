package br.edu.atitus.pedro.bartz.zoo_digital.animais;

import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Voador;

public class Morcego extends Mamifero implements Voador {

    public Morcego(String nome, int idade) {
        super(nome, idade, true); // true = tem pelo
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está emitindo ultrassom.");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo frutas.");
    }

    @Override
    public void voar() {
        System.out.println(getNome() + " está voando na caverna.");
    }
}