public class MsgVisitor implements Visitor{
    @Override
    public void visit(Carro c) {
        System.out.println("Pague o IPVA");
    }

    @Override
    public void visit(Onibus o) {
        System.out.println("Verifique as licencas");
    }

    @Override
    public void visit(Bicicleta b) {
        System.out.println("Visite o parque");
    }
}
