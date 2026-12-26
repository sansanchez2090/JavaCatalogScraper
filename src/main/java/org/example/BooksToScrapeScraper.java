package org.example;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class BooksToScrapeScraper {

    public List<Libro> extraer(String html) {

        List<Libro> libros = new ArrayList<>();
        Document pagina = Jsoup.parse(html);

        for (Element tarjeta: pagina.select("article.product_pod")){
            Element link = tarjeta.selectFirst("h3 a");
            if (link == null) {
                IO.println("Sin enlace en tarjeta: " + tarjeta.text());
                continue;
            }
            String titulo = link.attr("title");
            String enlace = link.attr("href");
            Element precio = tarjeta.selectFirst(".price_color");
            if (precio == null) {
                IO.println("Sin Precio: " + titulo);
                continue; // pasa al siguiente libro
            }
            String textoPrecio = precio.text();
            try {
                BigDecimal precioFormateado = convertirPrecio(textoPrecio);
                libros.add(new Libro(titulo, precioFormateado, enlace));
            } catch (NumberFormatException e) {
                IO.println("Sin Precio: " + titulo + "("+textoPrecio+")");
            }
        }
        return libros;
    }

    private BigDecimal convertirPrecio(String texto) {
        return new BigDecimal(texto.replace("£", ""));
    }

}
