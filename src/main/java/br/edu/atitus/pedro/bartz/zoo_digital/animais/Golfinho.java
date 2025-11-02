package br.edu.atitus.pedro.bartz.zoo_digital.animais;

import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Predador; // <-- MUDANÇA AQUI (Adicionar import)

// Adicionar "Predador" na lista de interfaces
public class Golfinho extends Mamifero implements Nadador, Predador { // <-- MUDANÇA AQUI

    public Golfinho(String nome, int idade) {
        super(nome, idade, false);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() +  " está assoviando");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo peixinhos");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando em mar aberto");
    }

    // <-- MUDANÇA AQUI (Adicionar novo método)
    @Override
    public void cacar() {
        System.out.println(getNome() + " está caçando peixes em grupo.");
    }
}