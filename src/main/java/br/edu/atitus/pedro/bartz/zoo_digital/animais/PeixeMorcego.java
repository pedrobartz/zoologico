package br.edu.atitus.pedro.bartz.zoo_digital.animais;

import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Corredor; 
import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Voador;

public class PeixeMorcego extends Peixe {

    public PeixeMorcego(String nome, int idade) {
        super(nome, idade, "Salgada");
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está borbulhando");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo pesquenas algas");
    }
    
    
}
