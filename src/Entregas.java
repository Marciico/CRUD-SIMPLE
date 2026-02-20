public class Entregas {

    private  String codigoRastreio;
    private String endereco;
    private String status;
    private Motorista motoristaResponsavel;

    public Entregas(String codigoRastreio, String endereco) {
        this.codigoRastreio = codigoRastreio;
        this.endereco = endereco;
        this.status = "Pendente";
    }

    public void definirMotorista(Motorista motorista) {
        this.motoristaResponsavel = motorista;
        System.out.println(">>Motorista atribuido: " + "   " + motorista.getNome() + "   " + "assumiu a entrega" + "     " + codigoRastreio);
    }

    public void atualizarStatus(String novoStatus) {
        this.status = novoStatus;
        System.err.println("Status da entrega: " + codigoRastreio + " atualizado para: " + novoStatus);
    }

    public void exibirDados() {
      System.out.println("Entrega cód: " +"  "+ codigoRastreio +"  "
            + " | Endereço: "+"  "
                + endereco + "     " 
                   + " | Status: " + status);
    if (motoristaResponsavel != null) {
        System.out.println("Motorista Responsável: " + "       "
         + motoristaResponsavel.getNome());
    }else {
        System.out.println("Nenhum motorista atribuido");
    }
    System.out.println("-------------------------------------");
    }

    public String getCodigo() {
        return codigoRastreio;
    }

    public void setCodigoRastreio(String codigoRastreio) {
        this.codigoRastreio = codigoRastreio;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Motorista getMotoristaResponsavel() {
        return motoristaResponsavel;
    }

    public void setMotoristaResponsavel(Motorista motoristaResponsavel) {
        this.motoristaResponsavel = motoristaResponsavel;
    }

}  
    

