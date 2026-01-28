package br.com.javapt.parser;

import br.com.javapt.lexico.*;
import br.com.javapt.ast.*;
import br.com.javapt.semantico.*;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ParserTest {

    // ===================== TESTES SINTÁTICOS =====================

    @Test
    void testaProgramaSimplesValido() {
        String codigo = """
            programa {
                inteiro x;
                x = 10;
            }
        """;

        Scanner scanner = new Scanner(codigo);
        List<Token> tokens = scanner.scan();

        Parser parser = new Parser(tokens);
        Program program = parser.parse();

        assertNotNull(program);
        assertEquals(2, program.statements.size());
    }

    @Test
    void testaSeSenaoValido() {
        String codigo = """
            programa {
                inteiro x;
                se (x > 0) {
                    x = x - 1;
                } senao {
                    x = 0;
                }
            }
        """;

        Program program = new Parser(new Scanner(codigo).scan()).parse();

        assertEquals(2, program.statements.size());
        assertTrue(program.statements.get(1) instanceof IfStmt);
    }

    @Test
    void testaEnquantoValido() {
        String codigo = """
            programa {
                inteiro x;
                enquanto (x > 0) {
                    x = x - 1;
                }
            }
        """;

        Program program = new Parser(new Scanner(codigo).scan()).parse();

        assertEquals(2, program.statements.size());
        assertTrue(program.statements.get(1) instanceof WhileStmt);
    }

    @Test
    void erroSintaticoFaltaPontoVirgula() {
        String codigo = """
            programa {
                inteiro x
            }
        """;

        Parser parser = new Parser(new Scanner(codigo).scan());

        ParseException ex = assertThrows(ParseException.class, parser::parse);
        assertTrue(ex.getMessage().contains("Faltou ';'"));
    }

    // ===================== TESTES SEMÂNTICOS =====================

    @Test
    void erroSemanticoVariavelNaoDeclarada() {
        String codigo = """
            programa {
                x = 10;
            }
        """;

        Program program = new Parser(new Scanner(codigo).scan()).parse();
        SemanticAnalyzer semantico = new SemanticAnalyzer();

        SemanticException ex = assertThrows(
            SemanticException.class,
            () -> semantico.analisar(program)
        );

        assertTrue(ex.getMessage().contains("nao declarada"));
    }

    @Test
    void semanticoOkComSeEnquanto() {
        String codigo = """
            programa {
                inteiro x;
                x = 3;
                enquanto (x > 0) {
                    se (x > 1) {
                        x = x - 1;
                    } senao {
                        x = 0;
                    }
                }
            }
        """;

        Program program = new Parser(new Scanner(codigo).scan()).parse();
        SemanticAnalyzer semantico = new SemanticAnalyzer();

        assertDoesNotThrow(() -> semantico.analisar(program));
    }
}
