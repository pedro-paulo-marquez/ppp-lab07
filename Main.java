import java.util.ArrayList;

public class Main {
    static void main() {
        Contagem c = new Contagem();
        ExportToHTML html = new ExportToHTML();
        ExportToPDF pdf = new ExportToPDF();

        Paragrafo p = new Paragrafo();
        Imagem i = new Imagem();
        Tabela t = new Tabela();

        ArrayList<Elemento> elementos = new ArrayList<>();
        elementos.add(p);
        elementos.add(i);
        elementos.add(t);
        for (Elemento elemento : elementos) {
           elemento.accept(c);
            elemento.accept(html);
            elemento.accept(pdf);
        }


    }
}