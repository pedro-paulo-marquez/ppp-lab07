public class Contagem implements Visitor {
    @Override
    public void visit(Paragrafo p) {
        System.out.println("Contando as palavras");
    }

    @Override
    public void visit(Imagem i) {

    }

    @Override
    public void visit(Tabela t) {

    }
}
