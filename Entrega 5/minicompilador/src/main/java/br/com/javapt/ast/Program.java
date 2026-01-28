package br.com.javapt.ast;

import java.util.ArrayList;
import java.util.List;

public class Program extends ASTNode {
    public List<Stmt> statements = new ArrayList<>();
    public void addStmt(Stmt s) { statements.add(s); }
}
