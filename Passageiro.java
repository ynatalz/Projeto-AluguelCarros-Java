import java.util.ArrayList;

public class Passageiro extends Usuario {
     
    private ArrayList<String> historicoViagens;

    public Passageiro(String nome, String email, String senha) {
        super(nome, email, senha);
        this.historicoViagens = new ArrayList<>();
    }

    @Override
    public void tipoUsuario() {
        System.out.println("Passageiro");
    }

    // Funcionalidade para adicionar a string formatada no histórico
    public void adicionarViagemNoHistorico(String origem, java.time.LocalDate data) {
        String registro = "Origem: " + origem + " | Data: " + data.toString();
        this.historicoViagens.add(registro);
    }
    
    public void exibirHistorico() {
        System.out.println("Histórico de Viagens:");
        for (String viagem : historicoViagens) {
            System.out.println(viagem);
        }
    }
}