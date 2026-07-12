public class PrintVisitor implements Visitor {
    @Override
    public void visit(Carro c) {
        System.out.println("\tCARRO\nMarca: " + c.marca + "\nModelo: " + c.modelo + "\nCor: " + c.cor);
    }

    @Override
    public void visit(Onibus o) {
        System.out.println("\tONIBUS\nCapacidade: " + o.capacidade + "\nAno de Fabricacao: " + o.ano);
    }

    @Override
    public void visit(Bicicleta b) {
        System.out.println("\tBICICLETA\nCor: " + b.cor);
    }
}
