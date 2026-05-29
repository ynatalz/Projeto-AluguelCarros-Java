public class Motorista extends Usuario {
    private int CNH; 
    private double notaMedia; 
    private int viagensFeitas; 
    private int totalAvaliacoes; //funcionalidade extra de calcular a média 

    public Motorista(String nome, String email, String senha, int CNH, double notaMedia, int viagensFeitas) { 
        super(nome, email, senha); 
        this.CNH = CNH; 
        this.notaMedia = notaMedia; 
        this.viagensFeitas = viagensFeitas; 
        this.totalAvaliacoes = 0; 
    }

    @Override 
    public void tipoUsuario() { 
        System.out.println("Motorista");
    }

    //Método adicional exigido no projeto
    public void receberAvaliacao(int novaNota) { 
        double somaDasNotas = this.notaMedia * this.totalAvaliacoes; 
        this.totalAvaliacoes++; 
        this.notaMedia = (somaDasNotas + novaNota) / this.totalAvaliacoes; 
    }

   
    public int getCNH() {
        return CNH; 
    }

    public void setCNH(int CNH) { 
        this.CNH = CNH; 
    }

    public double getNotaMedia() {
        return notaMedia; 
    }

   
    public int getViagensFeitas() { 
        return viagensFeitas; 
    }

    public void setViagensFeitas(int viagensFeitas) { 
        this.viagensFeitas = viagensFeitas; 
    }
    public int getTotalAvaliacoes() {
        return totalAvaliacoes;
    }
}
