package br.com.javapt.ast;

public class WhileStmt extends Stmt {
    public Expr condicao;
    public Block corpo;

    public WhileStmt(Expr condicao, Block corpo) {
        this.condicao = condicao;
        this.corpo = corpo;
    }
}
