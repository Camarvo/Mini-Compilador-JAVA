package br.com.javapt.lexico;

import org.junit.jupiter.api.Test;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ScannerTest {

    @Test
    void testaPalavraReservada() {
        Scanner scanner = new Scanner("inteiro x;");
        List<Token> tokens = scanner.scan();
        assertEquals(TipoToken.INTEIRO, tokens.get(0).tipo);
    }

    @Test
    void testaNumeroDecimal() {
        Scanner scanner = new Scanner("decimal y = 10,5;");
        List<Token> tokens = scanner.scan();
        assertEquals(TipoToken.NUM_DEC, tokens.get(3).tipo);
    }

    @Test
    void testaComentario() {
        Scanner scanner = new Scanner("inteiro x; // comentario");
        List<Token> tokens = scanner.scan();
        assertEquals(TipoToken.INTEIRO, tokens.get(0).tipo);
        assertEquals(TipoToken.EOF, tokens.get(tokens.size()-1).tipo);
    }

    @Test
    void testaLeituraArquivo() throws Exception {
        Path arquivo = Path.of("teste.txt");
        java.nio.file.Files.writeString(arquivo, "inteiro a;");
        Scanner scanner = Scanner.fromFile(arquivo);
        List<Token> tokens = scanner.scan();
        assertEquals(TipoToken.INTEIRO, tokens.get(0).tipo);
        java.nio.file.Files.delete(arquivo);
    }
}