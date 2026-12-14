public class Reserva {
    static final int MAX_RESERVAS = 10;
    private String nomeHospede;
    private String tipoQuarto;
    private int quantidadeDias;
    private double diaria;

    public Reserva(String nomeHospede, String tipoQuarto, int quantidadeDias) {

        if (nomeHospede == null || nomeHospede.isBlank()) {
            throw new IllegalArgumentException("O nome do hóspede não pode ser vazio.");
        }

        if (tipoQuarto == null ||
                !(tipoQuarto.trim().equalsIgnoreCase("básico") ||
                        tipoQuarto.trim().equalsIgnoreCase("luxo") ||
                        tipoQuarto.trim().equalsIgnoreCase("presidencial"))) {
            throw new IllegalArgumentException(
                    "O tipo de quarto deve ser um desses: básico, luxo ou presidencial.");
        }
        if (quantidadeDias <= 0) {
            throw new IllegalArgumentException("A quantidade de dias deve ser maior que zero.");
        }
        this.nomeHospede = nomeHospede.trim();
        this.quantidadeDias = quantidadeDias;

        switch (tipoQuarto.toLowerCase().trim()) {
            case "básico":
                this.tipoQuarto = "Básico";
                this.diaria = 100.00;
                break;
            case "luxo":
                this.tipoQuarto = "Luxo";
                this.diaria = 200.00;
                break;
            case "presidencial":
                this.tipoQuarto = "Presidencial";
                this.diaria = 350.00;
                break;
        }
    }


    public String getNomeHospede() {
        return nomeHospede;
    }

    public void setNomeHospede(String nomeHospede) {
        this.nomeHospede = nomeHospede;
    }

    public String getTipoQuarto() {
        return tipoQuarto;
    }

    public void setTipoQuarto(String tipoQuarto) {
        this.tipoQuarto = tipoQuarto;
    }

    public int getQuantidadeDias() {
        return quantidadeDias;
    }

    public void setQuantidadeDias(int quantidadeDias) {
        this.quantidadeDias = quantidadeDias;
    }

    public double getDiaria() {
        return diaria;
    }

    public void setDiaria(double diaria) {
        this.diaria = diaria;
    }

    public double calculaTotalDiaria(){
        return diaria * quantidadeDias;
    }

    @Override
    public String toString() {
        return "Reserva{" +
                "nomeHospede='" + nomeHospede + '\'' +
                ", tipoQuarto='" + tipoQuarto + '\'' +
                ", quantidadeDias=" + quantidadeDias +
                ", diaria=" + diaria +
                ", total diarias=" + calculaTotalDiaria() +
                '}';
    }
}
