public class Bicicleta extends Veiculo {
    String cor;

    public Bicicleta(String cor) {
        this.cor = cor;
    }

    public void accept (Visitor v){
        v.visit(this);
    }
}
