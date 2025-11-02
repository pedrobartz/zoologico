package br.edu.atitus.pedro.bartz.zoo_digital.animais;

// Todo Reptil É UM Animal
public abstract class Reptil extends Animal {

    private String corEscamas;

    // Construtor que repassa as informações para a classe Animal
    public Reptil(String nome, int idade, String corEscamas) {
        super(nome, "Réptil", idade); // Define a espécie como "Réptil"
        this.corEscamas = corEscamas;
    }

    public String getCorEscamas() {
        return corEscamas;
    }

    public void setCorEscamas(String corEscamas) {
        this.corEscamas = corEscamas;
    }
    
    // Répteis (a maioria) botam ovos, assim como Aves
    public void botar() {
        System.out.println(this.getNome() + " está botando ovos.");
    }
}