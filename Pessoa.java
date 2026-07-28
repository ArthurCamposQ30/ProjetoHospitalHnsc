public class Pessoa {

    private String nome;
    private String dataNascimento;
    private String cpf;
    private String rg;

    public Pessoa(String nome, String dataNascimento, String cpf, String rg) {
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.cpf = cpf;
        this.rg = rg;
    }
    public Pessoa() {

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        if (cpf.length() < 11 || cpf.length() > 11) {
            throw new IllegalArgumentException("CPF inválido: deve ter 11 dígitos");
        } else if (cpf.length() == 11) {
            this.cpf = cpf;
        }
    }

    public String getRg() {
        return rg;
    }

    public void setRg(String rg) {
        this.rg = rg;
    }

    public void exibirInfo(){
        System.out.println("Nome:" + getNome());
        System.out.println("Data Nascimento:" + getDataNascimento());
        System.out.println("CPF:" + getCpf());
        System.out.println("RG:" + getRg());
    }
}
