import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

/* Projeto MackRide
   Integrantes: 
   Pedro Henrique Silva Guimarães (RA: 10749456)
   Paulo Alexandre (RA: 10751845)
   Isabella Gil Garcia (RA: 10754542)
   Maria Isabel Cassamasimo (RA: 10751919)
   Lucas Augusto Natal (RA: 10754141)
   Giovana Nunes Schumacher (RA: 10750064)

*/
public class Main {
    // Substituição dos arrays estáticos antigos por ArrayList, conforme exigido no docs
    static ArrayList<Motorista> motoristas = new ArrayList<>();
    static ArrayList<Passageiro> passageiros = new ArrayList<>();
    static ArrayList<Veiculo> veiculos = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        inicializarDadosDeTeste();

        boolean executando = true;

        while (executando) {
            System.out.println("\n===== SISTEMA MACKRIDE =====");
            System.out.println("1. Listar Usuários cadastrados");
            System.out.println("2. Listar Veículos da frota");
            System.out.println("3. Simular Reserva de Viagem");
            System.out.println("4. Sair do sistema");
            System.out.print("Escolha uma opção: ");
            
            int opcao = 0;
            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido.");
                continue;
            }

            switch (opcao) {
                case 1:
                    listarUsuarios();
                    break;
                case 2:
                    listarVeiculos();
                    break;
                case 3:
                    executarFluxoDeReserva(scanner);
                    break;
                case 4:
                    System.out.println("Encerrando o sistema MackRide. Até logo!");
                    executando = false;
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
        scanner.close();
    }

   
    public static void inicializarDadosDeTeste() {
        Motorista m1 = new Motorista("Carlos Silva", "carlos@email.com", "senha123", 112233, 4.5, 50);
        Motorista m2 = new Motorista("Ana Souza", "ana@email.com", "senha456", 445566, 4.9, 120);
        motoristas.add(m1);
        motoristas.add(m2);

        Passageiro p1 = new Passageiro("João Pedro", "joao@email.com", "senha789");
        passageiros.add(p1);

        CarroComum c1 = new CarroComum(true, "Chevrolet Onix", "ABC-1234", 25.0, m1);
        CarroVip c2 = new CarroVip(true, "BMW Série 3", "VIP-0001", 50.0, m2, true, true);
        veiculos.add(c1);
        veiculos.add(c2);
    }

    public static void listarUsuarios() {
        System.out.println("\n--- MOTORISTAS ---");
        for (Motorista m : motoristas) {
            m.imprimirDados();
            m.tipoUsuario(); // Demonstra a sobreposição (Override) 
            System.out.println("Nota Média: " + m.getNotaMedia() + " | Avaliações: " + m.getTotalAvaliacoes());
            System.out.println("------------------");
        }

        System.out.println("\n--- PASSAGEIROS ---");
        for (Passageiro p : passageiros) {
            p.imprimirDados();
            p.tipoUsuario(); // Demonstra a sobreposição (Override) 
            p.exibirHistorico();
            System.out.println("------------------");
        }
    }

    public static void listarVeiculos() {
        System.out.println("\n--- VEÍCULOS DISPONÍVEIS E INDISPONÍVEIS ---");
        for (int i = 0; i < veiculos.size(); i++) {
            Veiculo v = veiculos.get(i);
            System.out.println("ID do Veículo [" + i + "]");
            v.imprimirDados();
            System.out.println("Status: " + (v.verificarDisponibilidade() ? "Livre" : "Em viagem"));
            System.out.println("------------------");
        }
    }

    public static void executarFluxoDeReserva(Scanner scanner) {
        System.out.println("\n--- NOVA RESERVA ---");
        
        // 1. Seleção de Passageiro
        System.out.println("Selecione o ID do Passageiro (0 a " + (passageiros.size() - 1) + "):");
        int idPassageiro = Integer.parseInt(scanner.nextLine());
        Passageiro passageiroEscolhido = passageiros.get(idPassageiro);

        // 2. Seleção de Veículo
        listarVeiculos();
        System.out.println("Selecione o ID do Veículo para a viagem:");
        int idVeiculo = Integer.parseInt(scanner.nextLine());
        Veiculo veiculoEscolhido = veiculos.get(idVeiculo);

        // Verifica se o veículo escolhido realmente está disponível antes de prosseguir
        if (!veiculoEscolhido.verificarDisponibilidade()) {
            System.out.println("Atenção: Este veículo não está disponível no momento. Reserva cancelada.");
            return;
        } 


        // 3. Captura da Origem para o histórico
        System.out.println("Digite o local de origem (ex: Mackenzie Alphaville):");
        String origem = scanner.nextLine();

        // 4. Instanciação da reserva com LocalDate 
        LocalDate dataAtual = LocalDate.now();
        ReservarViagem reserva = new ReservarViagem(passageiroEscolhido, veiculoEscolhido, dataAtual, origem);

        // 5. Teste da Sobrecarga (Overload) do método de custo 
        System.out.println("Deseja incluir a taxa de serviço da plataforma? (S/N)");
        String respostaTaxa = scanner.nextLine().trim().toUpperCase();
        
        if (respostaTaxa.equals("S")) {
            reserva.calcularCusto(true); // Chama o método com parâmetro
        } else {
            reserva.calcularCusto(); // Chama o método padrão
        }

        // 6. Confirma a reserva e altera o estado do veículo
        reserva.reservarViagem();

        // 7. Funcionalidade Extra: Avaliação do Motorista 
        System.out.println("\nViagem concluída! Por favor, avalie o motorista de 0 a 5:");
        int nota = Integer.parseInt(scanner.nextLine());
        
        // Recuperamos o motorista através do veículo (casting necessário porque o atributo é da classe Usuario)
        // Isso prova que os dados estão interligados por composição
        Motorista motoristaDaViagem = (Motorista) veiculoEscolhido.getMotorista(); 
        motoristaDaViagem.receberAvaliacao(nota);
        
        System.out.println("Avaliação registrada com sucesso. Obrigado!");
    }
}