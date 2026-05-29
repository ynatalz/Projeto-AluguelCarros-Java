// CarroVip.java
public class CarroVip extends Veiculo {
    private boolean servicoDeBordo;
    private boolean wiFi;

    public CarroVip(boolean disponivel, String modelo, String placa, double precoPorViagem, Usuario motorista, boolean servicoDeBordo, boolean wiFi) {
        super(disponivel, modelo, placa, precoPorViagem, motorista);
        this.servicoDeBordo = servicoDeBordo;
        this.wiFi = wiFi;
    }

    @Override
    public double calcularCusto() {
        double precoBase = getPrecoPorViagem();
       
        if (servicoDeBordo) precoBase += 15.0;
        if (wiFi) precoBase += 5.0;
        return precoBase;
    }
}