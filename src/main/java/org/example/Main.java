package org.example;

import java.math.BigDecimal;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        String html = """
                    <article class="product_pod">
                      <h3><a href="libro-3.html" title="Rayuela">Rayuela</a></h3>
                      <p class="price_color">Agotado</p>
                    </article>
                   <article class="product_pod">
                     <h3><a href="libro-1.html" title="El principito">El princi...</a></h3>
                     <p class="price_color">£20.50</p>
                   </article>
                   """;

        BooksToScrapeScraper booksToScrapeScraper = new BooksToScrapeScraper();
        List<Libro> libros = booksToScrapeScraper.extraer(html);

        for (Libro libro: libros){
            String titulo = libro.titulo();
            BigDecimal precio = libro.precio();
            String enlace = libro.enlace();
            IO.println(titulo + " | " + precio + " | " + enlace);
        }

    }
}
