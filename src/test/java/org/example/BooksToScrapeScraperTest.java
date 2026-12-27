package org.example;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class BooksToScrapeScraperTest {

    private final BooksToScrapeScraper scraper = new BooksToScrapeScraper();

    @Test
    void extraeUnLibroConPrecio() {
        // Preparar
        String html = """
            <article class="product_pod">
              <h3><a href="libro-1.html" title="El principito">El princi...</a></h3>
              <p class="price_color">£20.50</p>
            </article>
            """;

        // Ejecutar
        List<Libro> libros = scraper.extraer(html);

        // Verificar
        assertEquals(1, libros.size());
        assertEquals("El principito", libros.getFirst().titulo());
        assertEquals(new BigDecimal("20.50"), libros.getFirst().precio());
        assertEquals("libro-1.html", libros.getFirst().enlace());
    }

    @Test
    void ignoraLibroConPrecioInvalido() {
        // Preparar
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
        // Ejecutar
        List<Libro> libros = scraper.extraer(html);

        //Verificar
        assertEquals(new BigDecimal("20.50"), libros.getFirst().precio());
        assertEquals(1, libros.size());

    }

    @Test
    void ignoraLibroSinPrecio() {
        // Preparar
        String html = """
                    <article class="product_pod">
                      <h3><a href="libro-3.html" title="Rayuela">Rayuela</a></h3>
                    </article>
                    <article class="product_pod">
                     <h3><a href="libro-1.html" title="El principito">El princi...</a></h3>
                     <p class="price_color">£20.50</p>
                    </article>
                    """;
        // Ejecutar
        List<Libro> libros = scraper.extraer(html);

        //Verificar
        assertEquals(new BigDecimal("20.50"), libros.getFirst().precio());
        assertEquals(1, libros.size());

    }

    @Test
    void devuelveListaVaciaSiNoHayLibros() {
        //Preparar
        String html = "";

        //Ejecutar
        List<Libro> libros = scraper.extraer(html);

        //Verificar
        assertTrue(libros.isEmpty());

    }

    @Test
    void leerPaginaDesdeUnArchivo() throws IOException {
        String html = Files.readString(Path.of("src/test/resources/catalogo.html"));

        List<Libro> libros = scraper.extraer(html);

        assertEquals(20, libros.size());
    }
}