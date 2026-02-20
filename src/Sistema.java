import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Sistema {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        List<Entregas> listaDeEntregas = new ArrayList<>();
        
        // Simulação do Banco de Dados de Motoristas
        List<Motorista> listaDeMotoristas = new ArrayList<>();
        listaDeMotoristas.add(new Motorista("João (Feira)", "1111"));
        listaDeMotoristas.add(new Motorista("Maria (Salvador)", "2222"));
        listaDeMotoristas.add(new Motorista("Pedro (Serrinha)", "3333"));

        int opcao = 0;

        while (opcao != 5) {
            System.out.println("\n=== MENU LOGÍSTICA ===");
            System.out.println("1. Cadastrar Nova Entrega");
            System.out.println("2. Listar Todas as Entregas");
            System.out.println("3. Atualizar Status de Entrega");
            System.out.println("4. Excluir Entrega");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = leitor.nextInt();
            leitor.nextLine(); // Limpeza de buffer

            if (opcao == 1) {
                // --- 1. CADASTRAR ---
                System.out.print("Código: ");
                String codigo = leitor.nextLine();

                System.out.print("Endereço: ");
                String endereco = leitor.nextLine();

                Entregas novaEntrega = new Entregas(codigo, endereco);

                System.out.println("Escolha o motorista:");
                for (int i = 0; i < listaDeMotoristas.size(); i++) {
                    System.out.println("[" + i + "] " + listaDeMotoristas.get(i).getNome());
                }
                System.out.print("Digite o número do motorista: ");
                int idx = leitor.nextInt();
                leitor.nextLine(); // Limpeza

                // Associa e salva
                novaEntrega.definirMotorista(listaDeMotoristas.get(idx));
                listaDeEntregas.add(novaEntrega);
                System.out.println(">> Entrega cadastrada com sucesso!");

            } else if (opcao == 2) {
                // --- 2. LISTAR ---
                System.out.println("\n--- RELATÓRIO DE ENTREGAS ---");
                if (listaDeEntregas.isEmpty()) {
                    System.out.println("Nenhuma entrega cadastrada.");
                } else {
                    for (Entregas e : listaDeEntregas) {
                        e.exibirDados();
                    }
                }

            } else if (opcao == 3) {
                // --- 3. ATUALIZAR STATUS ---
                System.out.print("Digite o código da entrega para atualizar: ");
                String codigoBusca = leitor.nextLine();
                
                boolean encontrou = false;

                for (Entregas e : listaDeEntregas) {
                    // Usa o getCodigo() que criamos
                    if (e.getCodigo().equals(codigoBusca)) {
                        System.out.println("Entrega localizada: " + e.getCodigo());
                        System.out.print("Digite o novo status (ex: Entregue): ");
                        String novoStatus = leitor.nextLine();
                        
                        e.atualizarStatus(novoStatus);
                        encontrou = true;
                        break; // Para o loop pois já achou
                    }
                }

                if (!encontrou) { // O mesmo que (encontrou == false)
                    System.out.println("Erro: Nenhuma entrega com código " + codigoBusca + " foi encontrada.");
                }

            } else if (opcao == 4) {
                // --- 4. EXCLUIR ---
                System.out.print("Digite o código da entrega para excluir: ");
                String codigoExcluir = leitor.nextLine();

                Entregas entregaExcluir = null; //Variavel auxiliar para armazenar a entrega a ser excluida
                
                // 1. Primeiro a gente procura a entrega
                for (Entregas e : listaDeEntregas) {
                    if (e.getCodigo().equals(codigoExcluir)) {
                        entregaExcluir = e; //Armazena a entrega a ser excluida
                        break; //Para o loop pois achou
                    }
                }
                //2. Se encontrou a entrega, exclui
                if (entregaExcluir != null) {
                    listaDeEntregas.remove(entregaExcluir);
                    System.out.println(">> Entrega " + codigoExcluir + " excluida com sucesso!");
                } else {
                    System.out.println("Erro: Nenhuma entrega com código " + codigoExcluir + " foi encontrada.");
                }
            } else if (opcao == 5) {
                // --- 5. SAIR ---
                System.out.println("Saindo do sistema...");
            }    
                
              
             
             else {
                System.out.println("Opção inválida!");
            }
        }
        

    
        leitor.close();
    }
}