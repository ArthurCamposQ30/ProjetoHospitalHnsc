import InterfacesHNSC.Recepcao.PlanoDeSaude;

public class Pacientes extends Pessoa{

    private String endereco;
    private String telefone;
    private PlanoDeSaude planoSaude;

    public Pacientes(String nome, String dataNascimento, String cpf, PlanoDeSaude planoSaude, String rg, String endereco, String telefone) {
        super(nome, dataNascimento, cpf,rg);
        this.endereco = endereco;
        this.telefone = telefone;
        this.planoSaude = planoSaude;
    }
    public Pacientes() {
        super();
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public PlanoDeSaude getPlanoSaude() {
        return planoSaude;
    }
    public void setPlanoSaude(PlanoDeSaude planoSaude) {
        this.planoSaude = planoSaude;
    }

    @Override
    public void exibirInfo(){
        super.exibirInfo();
        System.out.println("Endereço: " + this.getEndereco());
        System.out.println("Telefone: " + this.getTelefone());
        System.out.println("Plano Saude: " + this.getPlanoSaude());
    }
}




