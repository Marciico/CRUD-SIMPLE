public class Motorista {

    private String nome;
    private String cnh;


public Motorista (String nome, String cnh) {
    this.nome = nome;
    this.cnh = cnh;
}

public String getNome() {
    return this.nome;
}

public String getCnh() {
    return this.cnh;
}

public void setNome(String nome) {
    this.nome = nome;
}

public void setCnh(String cnh) {
    this.cnh = cnh;
}

public String toString() {
    return "Motorista: " + this.getNome() + " CNH: " + this.getCnh();
}

public void exibirDados() {
    System.out.println(this.toString());
}

}
