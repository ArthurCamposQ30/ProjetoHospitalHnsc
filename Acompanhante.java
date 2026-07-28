public class Acompanhante extends Pessoa{

    private NivelParentesco parentesco;

    public Acompanhante(String nome, String dataNascimento, String cpf, String rg, NivelParentesco parentesco) {
        super(nome, dataNascimento, cpf, rg);
        this.parentesco = parentesco;
    }

    public Acompanhante() {
    }

    public void setParentesco(NivelParentesco parentesco) {
        this.parentesco = parentesco;
    }

    public NivelParentesco getParentesco() {
        return parentesco;
    }
}
