import java.time.LocalDate;

public class ReservarViagem {
    private Veiculo veiculo;
    private Passageiro passageiro; 
    private LocalDate dataViagem; 
    private String origem; 
    private double custo;

   
    public ReservarViagem(Passageiro passageiro, Veiculo veiculo, LocalDate dataViagem, String origem) {
        this.passageiro = passageiro;
        this.veiculo = veiculo;
        this.dataViagem = dataViagem;
        this.origem = origem;
    }

   
    public double calcularCusto() {
        this.custo = veiculo.calcularCusto();
        return this.custo;
    }

    public double calcularCusto(boolean incluirTaxaServico) {
        double valor = veiculo.calcularCusto();
        if (incluirTaxaServico) {
            valor += 10.0; // Taxa de serviço da plataforma
        }
        this.custo = valor;
        return this.custo;
    }

    public void reservarViagem() {
        if (veiculo.verificarDisponibilidade()) {
            calcularCusto(true); 
            System.out.println("Reserva confirmada!");
            System.out.println("Data: " + dataViagem.toString());
            System.out.println("Custo Total: R$" + custo);
            
            veiculo.setDisponivel(false);
            
            // Salva no histórico do passageiro 
            passageiro.adicionarViagemNoHistorico(this.origem, this.dataViagem);
        } else {
            System.out.println("Veículo Indisponível no momento.");
        }
    }
}