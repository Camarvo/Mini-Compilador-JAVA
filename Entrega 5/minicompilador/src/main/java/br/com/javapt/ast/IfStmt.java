package br.com.javapt.ast;

public class IfStmt extends Stmt {
    public Expr condicao;
    public Block entaoBloco;
    public Block senaoBloco; // pode ser null

    public IfStmt(Expr condicao, Block entao, Block senao) {
        this.condicao = condicao;
        this.entaoBloco = entao;
        this.senaoBloco = senao;
    }
}
