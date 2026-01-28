package br.com.javapt.ast;

import br.com.javapt.lexico.TipoToken;

public class Binary extends Expr {
    public Expr esquerda;
    public TipoToken operador;
    public Expr direita;

    public Binary(Expr e, TipoToken op, Expr d) {
        esquerda = e;
        operador = op;
        direita = d;
    }
}
