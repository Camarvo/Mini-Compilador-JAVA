package br.com.javapt.ast;

import br.com.javapt.lexico.TipoToken;

public class Unary extends Expr {

    public final TipoToken operator;
    public final Expr right;

    public Unary(TipoToken operator, Expr right) {
        this.operator = operator;
        this.right = right;
    }
}
