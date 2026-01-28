package br.com.javapt.ast;

public class Literal extends Expr {
    public Object valor;
    public Literal(Object v) { valor = v; }
}
