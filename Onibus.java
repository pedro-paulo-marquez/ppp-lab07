public class Onibus extends Veiculo {
    int capacidade;

    public Onibus(int capacidade, int ano) {
        this.capacidade = capacidade;
        this.ano = ano;
    }

    int ano;
    public void accept (Visitor v){
        v.visit(this);
    }
}
