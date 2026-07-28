public class Funcionario extends Pessoa {

    private String phone;
    private String email;
    private String senha;

    public Funcionario(String nome, String dataNascimento, String cpf, String rg, String phone, String email, String senha) {
        super(nome, dataNascimento, cpf,rg);
        this.phone = phone;
        this.email= email;
        this.senha = senha;
    }

    public Funcionario() {
        super();
    }


    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    @Override
    public void exibirInfo(){
        super.exibirInfo();
        System.out.println("Celular: " + getPhone());
        System.out.println("Email: " + getEmail());
        System.out.println("Senha: " + getSenha());

    }

    public class UserTi extends Funcionario {};

    public class Recepcionista extends Funcionario {};
}
