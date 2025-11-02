package br.edu.atitus.pedro.bartz.zoo_digital.app;

// Imports de todos os seus animais
import br.edu.atitus.pedro.bartz.zoo_digital.animais.*;

// Imports de todas as suas interfaces (comportamentos)
import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Corredor;
import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Voador;
import br.edu.atitus.pedro.bartz.zoo_digital.comportamentos.Predador;

import java.io.IOException; // Necessário para o limparConsole
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ZooDigitalApp {

    private static List<Animal> zooList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Bem-vindo ao Zoo Digital!");
        System.out.println("Pressione Enter para começar...");
        scanner.nextLine();

        // Loop contínuo do menu
        while (true) {
            limparConsole(); // <-- NOVO: Tenta limpar o console
            
            exibirMenu();
            try {
                int opcao = Integer.parseInt(scanner.nextLine()); 

                switch (opcao) {
                    case 1:
                        cadastrarAnimal();
                        break;
                    case 2:
                        listarTodosAnimais();
                        break;
                    case 3:
                        listarCorredores();
                        break;
                    case 4:
                        listarNadadores();
                        break;
                    case 5:
                        listarVoadores();
                        break;
                    case 6:
                        listarPredadores();
                        break;
                    case 7:
                        exibirTotalAnimais();
                        break;
                    case 0:
                        System.out.println("Obrigado por visitar o Zoo Digital. Até logo!");
                        scanner.close();
                        return; 
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: Por favor, digite um número válido.");
            } catch (Exception e) {
                System.out.println("Ocorreu um erro inesperado: " + e.getMessage());
            }

            System.out.println("\nPressione Enter para continuar...");
            scanner.nextLine();
        }
    }

    /**
     * NOVO MÉTODO: Tenta limpar o console.
     * (Provavelmente não funcionará na IDE, então imprime 50 linhas em branco)
     */
    private static void limparConsole() {
        try {
            String os = System.getProperty("os.name");

            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                // Assume Linux/Mac
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (IOException | InterruptedException e) {
            // Se falhar (ex: dentro da IDE), apenas imprime linhas novas
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }

    /**
     * Apenas exibe as opções do menu principal.
     */
    private static void exibirMenu() {
        System.out.println("--- Menu Principal ---");
        System.out.println("1. Cadastrar Animal");
        System.out.println("2. Listar Todos os Animais");
        System.out.println("3. Listar Animais Corredores");
        System.out.println("4. Listar Animais Nadadores");
        System.out.println("5. Listar Animais Voadores");
        System.out.println("6. Listar Animais Predadores");
        System.out.println("7. Exibir Total de Animais");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    // --- Opção 1: Cadastrar ---
    private static void cadastrarAnimal() {
        System.out.println("\n--- Cadastrar Animal ---");
        System.out.println("Qual tipo de animal deseja cadastrar?");
        System.out.println("--- Mamíferos ---");
        System.out.println("1. Cachorro");
        System.out.println("2. Golfinho");
        System.out.println("3. Leão");
        System.out.println("4. Morcego");
        System.out.println("--- Aves ---");
        System.out.println("5. Pato");
        System.out.println("6. Pinguim");
        System.out.println("7. Águia");
        System.out.println("8. Avestruz");
        System.out.println("--- Peixes ---");
        System.out.println("9. Traíra");
        System.out.println("10. Peixe-Morcego");
        System.out.println("11. Tubarão");
        System.out.println("12. Peixe-Palhaço");
        System.out.println("--- Répteis ---");
        System.out.println("13. Jacaré");
        System.out.println("14. Cobra");
        System.out.println("15. Tartaruga Marinha");
        System.out.println("16. Lagarto");
        
        System.out.print("Tipo: ");
        int tipo = Integer.parseInt(scanner.nextLine());

        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Idade: ");
        int idade = Integer.parseInt(scanner.nextLine());

        Animal novoAnimal = null; 

        switch (tipo) {
            // --- Mamíferos ---
            case 1: // Cachorro
                System.out.print("Raça: ");
                String raca = scanner.nextLine();
                novoAnimal = new Cachorro(nome, idade, raca);
                break;
            case 2: // Golfinho
                novoAnimal = new Golfinho(nome, idade);
                break;
            case 3: // Leão
                novoAnimal = new Leao(nome, idade);
                break;
            case 4: // Morcego
                novoAnimal = new Morcego(nome, idade);
                break;
            // --- Aves ---
            case 5: // Pato
                System.out.print("Cor das Penas: ");
                String corPato = scanner.nextLine();
                novoAnimal = new Pato(nome, idade, corPato);
                break;
            case 6: // Pinguim
                System.out.print("Cor das Penas: ");
                String corPinguim = scanner.nextLine();
                novoAnimal = new Pinguim(nome, idade, corPinguim);
                break;
            case 7: // Águia
                System.out.print("Cor das Penas: ");
                String corAguia = scanner.nextLine();
                novoAnimal = new Aguia(nome, idade, corAguia);
                break;
            case 8: // Avestruz
                System.out.print("Cor das Penas: ");
                String corAvestruz = scanner.nextLine();
                novoAnimal = new Avestruz(nome, idade, corAvestruz);
                break;
            // --- Peixes ---
            case 9: // Traíra
                novoAnimal = new Traira(nome, idade);
                break;
            case 10: // Peixe-Morcego
                novoAnimal = new PeixeMorcego(nome, idade);
                break;
            case 11: // Tubarão
                novoAnimal = new Tubarao(nome, idade);
                break;
            case 12: // Peixe-Palhaço
                novoAnimal = new PeixePalhaco(nome, idade);
                break;
            // --- Répteis ---
            case 13: // Jacaré
                novoAnimal = new Jacare(nome, idade);
                break;
            case 14: // Cobra
                System.out.print("Cor das Escamas: ");
                String corCobra = scanner.nextLine();
                novoAnimal = new Cobra(nome, idade, corCobra);
                break;
            case 15: // Tartaruga Marinha
                novoAnimal = new TartarugaMarinha(nome, idade);
                break;
            case 16: // Lagarto
                System.out.print("Cor das Escamas: ");
                String corLagarto = scanner.nextLine();
                novoAnimal = new Lagarto(nome, idade, corLagarto);
                break;
            default:
                System.out.println("Tipo inválido. Animal não cadastrado.");
                return; 
        }

        zooList.add(novoAnimal);
        System.out.println(nome + " foi cadastrado com sucesso!");
    }

    // --- Opção 2: Listar Todos ---
    private static void listarTodosAnimais() {
        System.out.println("\n--- Lista de Todos os Animais ---");
        if (zooList.isEmpty()) {
            System.out.println("O zoo está vazio.");
            return;
        }
        for (Animal animal : zooList) {
            System.out.println("--------------------");
            System.out.println("Nome: " + animal.getNome());
            System.out.println("Idade: " + animal.getIdade());
            System.out.println("Espécie: " + animal.getEspecie());
            
            animal.emitirSom();
            animal.comer();
        }
    }

    // --- Opção 3: Listar Corredores ---
    private static void listarCorredores() {
        System.out.println("\n--- Animais Corredores ---");
        int count = 0;
        for (Animal animal : zooList) {
            if (animal instanceof Corredor) {
                System.out.println("--------------------");
                System.out.println("Nome: " + animal.getNome() + " (" + animal.getEspecie() + ")");
                
                Corredor corredor = (Corredor) animal;
                corredor.correr();
                count++;
            }
        }
        if (count == 0) System.out.println("Nenhum animal corredor encontrado.");
    }

    // --- Opção 4: Listar Nadadores ---
    private static void listarNadadores() {
        System.out.println("\n--- Animais Nadadores ---");
        int count = 0;
        for (Animal animal : zooList) {
            if (animal instanceof Nadador) {
                System.out.println("--------------------");
                System.out.println("Nome: " + animal.getNome() + " (" + animal.getEspecie() + ")");
                Nadador nadador = (Nadador) animal;
                nadador.nadar();
                count++;
            }
        }
        if (count == 0) System.out.println("Nenhum animal nadador encontrado.");
    }

    // --- Opção 5: Listar Voadores ---
    private static void listarVoadores() {
        System.out.println("\n--- Animais Voadores ---");
        int count = 0;
        for (Animal animal : zooList) {
            if (animal instanceof Voador) {
                System.out.println("--------------------");
                System.out.println("Nome: " + animal.getNome() + " (" + animal.getEspecie() + ")");
                Voador voador = (Voador) animal;
                voador.voar();
                count++;
            }
        }
        if (count == 0) System.out.println("Nenhum animal voador encontrado.");
    }

    // --- Opção 6: Listar Predadores ---
    private static void listarPredadores() {
        System.out.println("\n--- Animais Predadores ---");
        int count = 0;
        for (Animal animal : zooList) {
            if (animal instanceof Predador) {
                System.out.println("--------------------");
                System.out.println("Nome: " + animal.getNome() + " (" + animal.getEspecie() + ")");
                Predador predador = (Predador) animal;
                predador.cacar();
                count++;
            }
        }
        if (count == 0) System.out.println("Nenhum animal predador encontrado.");
    }

    // --- Opção 7: Total ---
    private static void exibirTotalAnimais() {
        System.out.println("\nTotal de animais cadastrados no Zoo: " + Animal.getContador());
    }
}