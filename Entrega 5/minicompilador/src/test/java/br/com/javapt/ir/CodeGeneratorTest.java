package br.com.javapt.ir;

import br.com.javapt.ast.*;
import br.com.javapt.lexico.TipoToken;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CodeGeneratorTest {

    // ================= ATRIBUIÇÃO SIMPLES =================

    @Test
    void geraCodigoParaAtribuicaoSimples() {

        Program program = new Program();
        program.addStmt(
            new Assign(
                "x",
                new Binary(
                    new Literal(2),
                    TipoToken.MAIS,
                    new Literal(3)
                )
            )
        );

        CodeGenerator generator = new CodeGenerator();
        List<Instruction> ir = generator.generate(program);

        assertEquals(2, ir.size());
        assertEquals("temp1 = 2 + 3", ir.get(0).toString());
        assertEquals("x = temp1", ir.get(1).toString());
    }

    // ================= SE / SENAO =================

    @Test
    void geraCodigoParaSeSenao() {

        Program program = new Program();
        program.addStmt(
            new IfStmt(
                new Variable("x"),
                new Block(List.of(
                    new Assign("x", new Literal(1))
                )),
                new Block(List.of(
                    new Assign("x", new Literal(0))
                ))
            )
        );

        CodeGenerator generator = new CodeGenerator();
        List<Instruction> ir = generator.generate(program);

        assertTrue(ir.stream().anyMatch(i -> i.toString().contains("se_falso")));
        assertTrue(ir.stream().anyMatch(i -> i.toString().contains("va_para")));
        assertTrue(ir.stream().anyMatch(i -> i.toString().contains("rotulo")));
    }

    // ================= ENQUANTO =================

    @Test
    void geraCodigoParaEnquanto() {

        Program program = new Program();
        program.addStmt(
            new WhileStmt(
                new Variable("x"),
                new Block(List.of(
                    new Assign(
                        "x",
                        new Binary(
                            new Variable("x"),
                            TipoToken.MENOS,
                            new Literal(1)
                        )
                    )
                ))
            )
        );

        CodeGenerator generator = new CodeGenerator();
        List<Instruction> ir = generator.generate(program);

        assertTrue(ir.get(0).toString().startsWith("rotulo"));
        assertTrue(ir.stream().anyMatch(i -> i.toString().contains("se_falso")));
        assertTrue(ir.stream().anyMatch(i -> i.toString().contains("va_para")));
    }
}
