package br.com.javapt.parser;

import br.com.javapt.lexico.*;
import br.com.javapt.ast.*;

import java.util.List;
import java.util.ArrayList;

public class Parser {

    private final List<Token> tokens;
    private int atual = 0;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    // ================= PROGRAMA =================

    public Program parse() {
        consume(TipoToken.PROGRAMA, "Esperado 'programa'");
        consume(TipoToken.ABRE_CHAVES, "Esperado '{'");

        Program program = new Program();

        while (!check(TipoToken.FECHA_CHAVES) && !isAtEnd()) {
            program.addStmt(statement());
        }

        consume(TipoToken.FECHA_CHAVES, "Esperado '}'");
        return program;
    }

    // ================= STATEMENTS =================

    private Stmt statement() {

        if (match(TipoToken.SE)) return se();
        if (match(TipoToken.ENQUANTO)) return enquanto();
        if (match(TipoToken.INTEIRO, TipoToken.DECIMAL, TipoToken.TEXTO)) return declaracao();

        return atribuicao();
    }

    // ================= SE / ENQUANTO =================

    private Stmt se() {
        consume(TipoToken.ABRE_PARENTESES, "Esperado '(' apos 'se'");
        Expr condicao = expressao();
        consume(TipoToken.FECHA_PARENTESES, "Esperado ')'");

        Block entao = bloco();

        Block senao = null;
        if (match(TipoToken.SENAO)) {
            senao = bloco();
        }

        return new IfStmt(condicao, entao, senao);
    }

    private Stmt enquanto() {
        consume(TipoToken.ABRE_PARENTESES, "Esperado '(' apos 'enquanto'");
        Expr condicao = expressao();
        consume(TipoToken.FECHA_PARENTESES, "Esperado ')'");

        Block corpo = bloco();
        return new WhileStmt(condicao, corpo);
    }

    // ================= BLOCO =================

    private Block bloco() {
        consume(TipoToken.ABRE_CHAVES, "Esperado '{'");

        List<Stmt> statements = new ArrayList<>();

        while (!check(TipoToken.FECHA_CHAVES) && !isAtEnd()) {
            statements.add(statement());
        }

        consume(TipoToken.FECHA_CHAVES, "Esperado '}'");
        return new Block(statements);
    }

    // ================= DECLARAÇÃO / ATRIBUIÇÃO =================

    private Stmt declaracao() {
        Token tipo = previous();
        Token nome = consume(TipoToken.IDENTIFICADOR, "Esperado identificador");

        Expr inicializador = null;
        if (match(TipoToken.IGUAL)) {
            inicializador = expressao();
        }

        consume(TipoToken.PONTO_VIRGULA, "Faltou ';'");
        return new VarDecl(tipo.tipo, nome.lexema, inicializador);
    }

    private Stmt atribuicao() {
        Token nome = consume(TipoToken.IDENTIFICADOR, "Esperado identificador");
        consume(TipoToken.IGUAL, "Esperado '='");
        Expr valor = expressao();
        consume(TipoToken.PONTO_VIRGULA, "Faltou ';'");
        return new Assign(nome.lexema, valor);
    }

    // ================= EXPRESSÕES =================

    private Expr expressao() {
        return expLogica();
    }

    private Expr expLogica() {
        Expr expr = expRelacional();

        while (match(TipoToken.E, TipoToken.OU)) {
            Token op = previous();
            Expr direita = expRelacional();
            expr = new Binary(expr, op.tipo, direita);
        }
        return expr;
    }

    private Expr expRelacional() {
        Expr expr = expAritmetica();

        if (match(
                TipoToken.IGUAL_IGUAL,
                TipoToken.DIFERENTE,
                TipoToken.MAIOR,
                TipoToken.MAIOR_IGUAL,
                TipoToken.MENOR,
                TipoToken.MENOR_IGUAL)) {

            Token op = previous();
            Expr direita = expAritmetica();
            expr = new Binary(expr, op.tipo, direita);
        }
        return expr;
    }

    private Expr expAritmetica() {
        Expr expr = termo();

        while (match(TipoToken.MAIS, TipoToken.MENOS)) {
            Token op = previous();
            Expr direita = termo();
            expr = new Binary(expr, op.tipo, direita);
        }
        return expr;
    }

    private Expr termo() {
        Expr expr = fator();

        while (match(TipoToken.MULT, TipoToken.DIV)) {
            Token op = previous();
            Expr direita = fator();
            expr = new Binary(expr, op.tipo, direita);
        }
        return expr;
    }

    private Expr fator() {

        if (match(TipoToken.NAO)) {
            Expr direita = fator();
            return new Unary(TipoToken.NAO, direita);
        }

        if (match(TipoToken.NUM_INT, TipoToken.NUM_DEC, TipoToken.STRING_LITERAL)) {
            return new Literal(previous().literal);
        }

        if (match(TipoToken.IDENTIFICADOR)) {
            return new Variable(previous().lexema);
        }

        if (match(TipoToken.ABRE_PARENTESES)) {
            Expr expr = expressao();
            consume(TipoToken.FECHA_PARENTESES, "Esperado ')'");
            return expr;
        }

        throw erro(peek(), "Expressao invalida");
    }

    // ================= AUXILIARES =================

    private boolean match(TipoToken... tipos) {
        for (TipoToken tipo : tipos) {
            if (check(tipo)) {
                advance();
                return true;
            }
        }
        return false;
    }

    private Token consume(TipoToken tipo, String mensagem) {
        if (check(tipo)) return advance();
        throw erro(peek(), mensagem);
    }

    private boolean check(TipoToken tipo) {
        return !isAtEnd() && peek().tipo == tipo;
    }

    private Token advance() {
        if (!isAtEnd()) atual++;
        return previous();
    }

    private boolean isAtEnd() {
        return peek().tipo == TipoToken.EOF;
    }

    private Token peek() {
        return tokens.get(atual);
    }

    private Token previous() {
        return tokens.get(atual - 1);
    }

    private ParseException erro(Token token, String msg) {
        return new ParseException(
            "[Linha " + token.linha + "] Erro sintatico: " + msg
        );
    }
}
