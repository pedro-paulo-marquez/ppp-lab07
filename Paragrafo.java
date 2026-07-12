public class Paragrafo extends Elemento {
    String p;

    @Override
    public void accept(Visitor v) {
        v.visit(this);
    }
}
