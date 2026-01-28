package br.com.javapt.ir;

import br.com.javapt.ast.*;
import br.com.javapt.lexico.TipoToken;

import java.util.ArrayList;
import java.util.List;

public class CodeGenerator {

    private final List<Instruction> instructions = new ArrayList<>();
    private int tempCount = 0;
    private int labelCount = 0;

    public List<Instruction> generate(Program program) {
        for (Stmt stmt : program.statements) {
            genStmt(stmt);
        }
        return instructions;
    }

    // ================= STATEMENTS =================

    private void genStmt(Stmt stmt) {

        if (stmt instanceof VarDecl v) {
            if (v.inicializador != null) {
                String value = genExpr(v.inicializador);
                instructions.add(new AssignInstr(v.nome, value));
            }
        }

        else if (stmt instanceof Assign a) {
            String value = genExpr(a.valor);
            instructions.add(new AssignInstr(a.nome, value));
        }

        else if (stmt instanceof Block b) {
            for (Stmt s : b.statements) {
                genStmt(s);
            }
        }

        else if (stmt instanceof IfStmt i) {
            String cond = genExpr(i.condicao);
            String rotuloSenao = newLabel();
            String rotuloFim = newLabel();

            instructions.add(new JumpInstr(cond, rotuloSenao, false));
            genStmt(i.entaoBloco);
            instructions.add(new GotoInstr(rotuloFim));

            instructions.add(new LabelInstr(rotuloSenao));
            if (i.senaoBloco != null) {
                genStmt(i.senaoBloco);
            }

            instructions.add(new LabelInstr(rotuloFim));
        }

        else if (stmt instanceof WhileStmt w) {
            String inicio = newLabel();
            String fim = newLabel();

            instructions.add(new LabelInstr(inicio));
            String cond = genExpr(w.condicao);
            instructions.add(new JumpInstr(cond, fim, false));

            genStmt(w.corpo);
            instructions.add(new GotoInstr(inicio));
            instructions.add(new LabelInstr(fim));
        }
    }

    // ================= EXPRESSÕES =================

    private String genExpr(Expr expr) {

        if (expr instanceof Literal l) {
            return l.valor.toString();
        }

        if (expr instanceof Variable v) {
            return v.nome;
        }

        if (expr instanceof Binary b) {
            String left = genExpr(b.esquerda);
            String right = genExpr(b.direita);
            String temp = newTemp();

            instructions.add(
                new BinaryInstr(
                    temp,
                    left,
                    operadorParaSimbolo(b.operador),
                    right
                )
            );
            return temp;
        }

        throw new RuntimeException("Expressao nao suportada");
    }

    // ================= OPERADORES =================

    private String operadorParaSimbolo(TipoToken tipo) {
        return switch (tipo) {
            case MAIS -> "+";
            case MENOS -> "-";
            case MULT -> "*";
            case DIV -> "/";
            case MAIOR -> ">";
            case MENOR -> "<";
            case IGUAL_IGUAL -> "==";
            case DIFERENTE -> "!=";
            default -> throw new RuntimeException("Operador nao suportado: " + tipo);
        };
    }

    // ================= AUX =================

    private String newTemp() {
        return "temp" + (++tempCount);
    }

    private String newLabel() {
        return "rotulo_" + (++labelCount);
    }
}
