package br.edu.atitus.pedro.bartz.zoo_digital.animais;

// Imports de Corredor e Voador removidos (estavam amarelos)
import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Predador; // <-- MUDANÇA AQUI (Adicionar import)

// Adicionar "Predador" na lista de interfaces
public class Traira extends Peixe implements Nadador, Predador { // <-- MUDANÇA AQUI

    public Traira(String nome, int idade) {
        super(nome, idade, "Doce");
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está borbulhando");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo lambaris");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando no rio");
    }
    
    // <-- MUDANÇA AQUI (Adicionar novo método)
    @Override
    public void cacar() {
        System.out.println(getNome() + " está esperando para dar o bote em outro peixe.");
    }
}