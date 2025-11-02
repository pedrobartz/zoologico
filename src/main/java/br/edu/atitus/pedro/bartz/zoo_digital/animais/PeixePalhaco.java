package br.edu.atitus.pedro.bartz.zoo_digital.animais;

import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Nadador;

public class PeixePalhaco extends Peixe implements Nadador {

    public PeixePalhaco(String nome, int idade) {
        super(nome, idade, "Salgada");
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está estalando (clicando).");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo zooplâncton.");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está se escondendo na anêmona.");
    }
}