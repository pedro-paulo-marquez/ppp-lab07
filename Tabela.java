public class Tabela extends Elemento {
    @Override
    public void accept(Visitor v) {
        v.visit(this);
    }
}
