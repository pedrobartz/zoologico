package br.edu.atitus.pedro.bartz.zoo_digital.animais;

import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Voador;
import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Predador;

public class Aguia extends Ave implements Voador, Predador {

    public Aguia(String nome, int idade, String corPenas) {
        super(nome, idade, corPenas);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está gritando (piando).");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo um coelho.");
    }

    @Override
    public void voar() {
        System.out.println(getNome() + " está voando alto nas montanhas.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está mergulhando para pegar uma presa.");
    }
}