package br.com.javapt.ast;

import br.com.javapt.lexico.TipoToken;

public class VarDecl extends Stmt {
    public TipoToken tipo;
    public String nome;
    public Expr inicializador;

    public VarDecl(TipoToken tipo, String nome, Expr init) {
        this.tipo = tipo;
        this.nome = nome;
        this.inicializador = init;
    }
}
