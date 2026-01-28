package br.com.javapt.ast;

public class Assign extends Stmt {
    public String nome;
    public Expr valor;

    public Assign(String nome, Expr valor) {
        this.nome = nome;
        this.valor = valor;
    }
}
