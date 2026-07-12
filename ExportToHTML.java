public class ExportToHTML implements Visitor {
    @Override
    public void visit(Paragrafo p) {
        System.out.println("Exportando o paragrafo para HTML");
    }

    @Override
    public void visit(Imagem i) {
        System.out.println("Exportando as imagens para HTML");
    }

    @Override
    public void visit(Tabela t) {
        System.out.println("Exportando as tabelas para HTML");
    }
}
