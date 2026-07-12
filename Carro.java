import org.jetbrains.annotations.NotNull;

public class Carro extends Veiculo {
    public String cor;
    public String marca;
    public String modelo;

    public Carro(String cor, String marca, String modelo) {
        this.cor = cor;
        this.marca = marca;
        this.modelo = modelo;
    }

    public void accept (Visitor v){
        v.visit(this);
    }
}
