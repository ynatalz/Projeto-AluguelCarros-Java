public abstract class Veiculo {
    private boolean disponivel;
    private String modelo;
    private String placa;
    private double precoPorViagem;
    private Usuario motorista; // Composição com a classe Usuario

    public Veiculo(boolean disponivel, String modelo, String placa, double precoPorViagem, Usuario motorista) {
        this.disponivel = disponivel;
        this.modelo = modelo;
        this.placa = placa;
        this.precoPorViagem = precoPorViagem;
        this.motorista = motorista;
    }

    public abstract double calcularCusto();

    public boolean verificarDisponibilidade() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public double getPrecoPorViagem() {
        return precoPorViagem;
    }
     public Usuario getMotorista() {
        return motorista; 
    }


    public void imprimirDados() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Placa: " + placa);
        System.out.println("Preço Base: " + precoPorViagem);
        System.out.println("--- Dados do Motorista Responsável ---");
        motorista.imprimirDados();
    }
}