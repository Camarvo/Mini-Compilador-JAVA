package br.com.javapt.semantico;

import br.com.javapt.ast.*;
import br.com.javapt.lexico.TipoToken;

public class SemanticAnalyzer {

    private final SymbolTable tabela = new SymbolTable();

    public void analisar(Program program) {
        for (Stmt stmt : program.statements) {
            analisarStmt(stmt);
        }
    }

    private void analisarStmt(Stmt stmt) {

        // ---------------- DECLARAÇÃO ----------------
        if (stmt instanceof VarDecl v) {

            if (tabela.existeNoEscopoAtual(v.nome)) {
                throw new SemanticException(
                    "Erro semantico: Variavel '" + v.nome + "' ja declarada"
                );
            }

            tabela.declarar(v.nome, v.tipo.name());

            if (v.inicializador != null) {
                String tipoExpr = analisarExpr(v.inicializador);
                if (!tipoExpr.equals(v.tipo.name())) {
                    throw new SemanticException(
                        "Erro semantico: Tipo incompativel na inicializacao de '" + v.nome + "'"
                    );
                }
            }
        }

        // ---------------- ATRIBUIÇÃO ----------------
        else if (stmt instanceof Assign a) {

            if (!tabela.existe(a.nome)) {
                throw new SemanticException(
                    "Erro semantico: Variavel '" + a.nome + "' nao declarada"
                );
            }

            String tipoVar = tabela.obterTipo(a.nome);
            String tipoExpr = analisarExpr(a.valor);

            if (!tipoVar.equals(tipoExpr)) {
                throw new SemanticException(
                    "Erro semantico: Tipos incompativeis na atribuicao de '" + a.nome + "'"
                );
            }
        }

        // ---------------- IF ----------------
        else if (stmt instanceof IfStmt i) {

            String tipoCondicao = analisarExpr(i.condicao);
            if (!tipoCondicao.equals("LOGICO")) {
                throw new SemanticException(
                    "Erro semantico: Condicao do 'se' deve ser logica"
                );
            }

            analisarBlock(i.entaoBloco);

            if (i.senaoBloco != null) {
                analisarBlock(i.senaoBloco);
            }
        }

        // ---------------- WHILE ----------------
        else if (stmt instanceof WhileStmt w) {

            String tipoCondicao = analisarExpr(w.condicao);
            if (!tipoCondicao.equals("LOGICO")) {
                throw new SemanticException(
                    "Erro semantico: Condicao do 'enquanto' deve ser logica"
                );
            }

            analisarBlock(w.corpo);
        }

        // ---------------- BLOCO ----------------
        else if (stmt instanceof Block b) {
            analisarBlock(b);
        }
    }

    // ================= EXPRESSÕES =================

    private String analisarExpr(Expr expr) {

        if (expr instanceof Literal l) {
            if (l.valor instanceof Integer) return "INTEIRO";
            if (l.valor instanceof Double) return "DECIMAL";
            if (l.valor instanceof String) return "TEXTO";
        }

        if (expr instanceof Variable v) {
            if (!tabela.existe(v.nome)) {
                throw new SemanticException(
                    "Erro semantico: Variavel '" + v.nome + "' nao declarada"
                );
            }
            return tabela.obterTipo(v.nome);
        }

        if (expr instanceof Binary b) {

            String tipoEsq = analisarExpr(b.esquerda);
            String tipoDir = analisarExpr(b.direita);

            // --------- ARITMÉTICAS ---------
            if (b.operador == TipoToken.MAIS ||
                b.operador == TipoToken.MENOS ||
                b.operador == TipoToken.MULT ||
                b.operador == TipoToken.DIV) {

                if (!tipoEsq.equals(tipoDir)) {
                    throw new SemanticException(
                        "Erro semantico: Operacao entre tipos incompativeis"
                    );
                }

                if (tipoEsq.equals("TEXTO")) {
                    throw new SemanticException(
                        "Erro semantico: Operacao aritmetica invalida com texto"
                    );
                }

                return tipoEsq;
            }

            // --------- RELACIONAIS / LÓGICAS ---------
            if (b.operador == TipoToken.IGUAL_IGUAL ||
                b.operador == TipoToken.DIFERENTE ||
                b.operador == TipoToken.MAIOR ||
                b.operador == TipoToken.MENOR ||
                b.operador == TipoToken.MAIOR_IGUAL ||
                b.operador == TipoToken.MENOR_IGUAL ||
                b.operador == TipoToken.E ||
                b.operador == TipoToken.OU) {

                if (!tipoEsq.equals(tipoDir)) {
                    throw new SemanticException(
                        "Erro semantico: Comparacao entre tipos diferentes"
                    );
                }

                return "LOGICO";
            }
        }

        throw new SemanticException("Erro semantico: Expressao invalida");
    }

    // ================= BLOCO / ESCOPO =================

    private void analisarBlock(Block bloco) {
        tabela.entrarEscopo();

        for (Stmt stmt : bloco.statements) {
            analisarStmt(stmt);
        }

        tabela.sairEscopo();
    }
}
