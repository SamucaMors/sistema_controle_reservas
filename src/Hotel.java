import java.util.Arrays;
import java.util.Scanner;

public class Hotel {
    private static final int MAX_RESERVAS = 10;
    private Reserva[] reservas;

    public Hotel(){
        this.reservas = new Reserva[MAX_RESERVAS];
    }

    public boolean cadastrarReserva(String nome, String tipoQuarto, int dias) {
        for (int i = 0; i < reservas.length; i++) {
            if (reservas[i] == null) {
                reservas[i] = new Reserva(nome, tipoQuarto, dias);
                return true;
            }
        }
        return false;
    }

    public String listarReservas() {
        return montarLista(reservas);
    }

    public String buscarPorNome(String nome) {
        StringBuilder resultado = new StringBuilder();
        for (int i = 0; i < reservas.length; i++) {
            if (reservas[i] != null && reservas[i].getNomeHospede().equalsIgnoreCase(nome.trim())) {
                resultado.append("Quarto ").append(i + 1).append(": ").append(reservas[i]).append("\n");
            }
        }
        return resultado.toString();
    }

    public String listarOrdenadasPorDias() {
        Reserva[] copia = Arrays.copyOf(reservas, reservas.length);
        Arrays.sort(copia, (r1, r2) -> {
            if (r1 == null) return r2 == null ? 0 : 1;
            if (r2 == null) return -1;
            return Integer.compare(r2.getQuantidadeDias(), r1.getQuantidadeDias());
        });
        return montarLista(copia);
    }

    public String mostrarOcupacao() {
        StringBuilder resultado = new StringBuilder();
        for (int i = 0; i < reservas.length; i++) {
            String situacao = (reservas[i] != null) ? "OCUPADO" : "VAGO";
            resultado.append("Quarto ").append(i + 1).append(" - ").append(situacao).append("\n");
        }
        return resultado.toString();
    }
    private String montarLista(Reserva[] lista) {
        StringBuilder resultado = new StringBuilder();
        for (int i = 0; i < lista.length; i++) {
            if (lista[i] != null) {
                resultado.append(lista[i]).append("\n");
            }
        }
        return resultado.toString();
    }

}
