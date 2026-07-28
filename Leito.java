public class Leito {

    private Blocos bloco;
    private int numBloco;
    private boolean ocupacao;

    public Leito(Blocos bloco, int numBloco, boolean ocupacao) {
        this.bloco = bloco;
        this.numBloco = numBloco;
        this.ocupacao = ocupacao;
    }

    public Leito() {

    }

    public Blocos getBloco() {

        return bloco;
    }

    public void setBloco(Blocos bloco) {

        this.bloco = bloco;
    }

    public int getNumBloco() {
        return numBloco;
    }

    public void setNumBloco(int numBloco) {
        if(numBloco > 15){
            System.out.println("Número de Leito inesistente");
        }
        else if (numBloco <= 15){
            this.numBloco = numBloco;
        }
    }

    public boolean isOcupacao() {

        return ocupacao;
    }

    public void setOcupacao(boolean ocupacao) {
        this.ocupacao = ocupacao;
        if(ocupacao == true) {
            System.out.println("Leito ja possui internação");
        }
        else if (ocupacao == false) {
            System.out.println("Leito não possui internação");
        }
    }
}
