package br.edu.atitus.pedro.bartz.zoo_digital.animais;

import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Predador;

public class Cobra extends Reptil implements Predador {

    public Cobra(String nome, int idade, String corEscamas) {
        super(nome, idade, corEscamas);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está sibilando (sssss).");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está engolindo um rato.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está dando o bote.");
    }
}