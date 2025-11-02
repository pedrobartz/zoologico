package br.edu.atitus.pedro.bartz.zoo_digital.animais;

// Os imports amarelos (Corredor e Voador) podem ser removidos, pois não são usados.
import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Predador; // <-- MUDANÇA AQUI (Adicionar import)


// Adicionar "Predador" na lista de interfaces
public class Pinguim extends Ave implements Nadador, Predador { // <-- MUDANÇA AQUI

    public Pinguim(String nome, int idade, String corPenas) {
        super(nome, idade, corPenas);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está grasnando");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo peixes");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando atrás de peixes");
    }
    
    @Override
    public void cacar() {
        // Mensagem correta para o pinguim
        System.out.println(getNome() + " está caçando Krill no gelo."); // <-- MUDANÇA AQUI
    }
}