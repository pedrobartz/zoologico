package br.edu.atitus.pedro.bartz.zoo_digital.animais;

import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Corredor;
import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Predador;

public class Lagarto extends Reptil implements Corredor, Predador {

    public Lagarto(String nome, int idade, String corEscamas) {
        super(nome, idade, corEscamas);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está sibilando.");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo insetos.");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está correndo para baixo de uma pedra.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está pegando um grilo com a língua.");
    }
}