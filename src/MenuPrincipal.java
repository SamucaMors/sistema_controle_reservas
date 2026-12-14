import java.util.Scanner;

public class MenuPrincipal {
    private Scanner input;
    private Hotel hotel;

    public MenuPrincipal(Scanner input, Hotel hotel) {
        this.input = input;
        this.hotel = hotel;
    }

    public void iniciar() {
        int opcao = 0;
        while (opcao != 6) {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    cadastrarReserva();
                    break;
                case 2:
                    exibirResultado(hotel.listarReservas(), "Nenhuma reserva cadastrada.");
                    break;
                case 3:
                    buscarPorNome();
                    break;
                case 4:
                    exibirResultado(hotel.listarOrdenadasPorDias(), "Nenhuma reserva cadastrada.");
                    break;
                case 5:
                    System.out.print(hotel.mostrarOcupacao());
                    break;
                case 6:
                    System.out.println("Tchau!");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    private void exibirMenu() {
        System.out.println();
        System.out.println("#################### - - MENU PRINCIPAL - - ####################");
        System.out.println("1 - Cadastrar nova reserva");
        System.out.println("2 - Listar reservas");
        System.out.println("3 - Buscar reserva por nome do hóspede");
        System.out.println("4 - Listar reservas ordenadas por número de dias");
        System.out.println("5 - Mostrar situação dos quartos");
        System.out.println("6 - Sair");
    }

    private void cadastrarReserva() {
        System.out.print("Digite o nome do hóspede: ");
        String nome = input.nextLine();
        System.out.print("Digite o tipo de quarto [Básico, Luxo, Presidencial]: ");
        String tipoQuarto = input.nextLine();
        int dias = lerInteiro("Digite a quantidade de dias que pretende ficar: ");

        try {
            if (hotel.cadastrarReserva(nome, tipoQuarto, dias)) {
                System.out.println("Reserva cadastrada com sucesso!");
            } else {
                System.out.println("Não há quartos vagos.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void buscarPorNome() {
        System.out.print("Digite o nome do hóspede: ");
        String nome = input.nextLine();
        exibirResultado(hotel.buscarPorNome(nome), "Nenhuma reserva encontrada para esse nome.");
    }

    private void exibirResultado(String texto, String mensagemVazia) {
        if (texto.isEmpty()) {
            System.out.println(mensagemVazia);
        } else {
            System.out.print(texto);
        }
    }


    private int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        try {
            return Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}