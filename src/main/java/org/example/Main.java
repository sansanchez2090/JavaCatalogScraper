package org.example;

import java.math.BigDecimal;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws IOException {

        String html = Files.readString(Path.of("src/test/resources/catalogo.html"));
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
