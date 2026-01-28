package br.com.javapt.ast;

import java.util.List;

public class Block extends Stmt {
    public List<Stmt> statements;

    public Block(List<Stmt> statements) {
        this.statements = statements;
    }
}
