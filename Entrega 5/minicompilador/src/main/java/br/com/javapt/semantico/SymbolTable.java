package br.com.javapt.semantico;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class SymbolTable {

    // Pilha de escopos
    private final Stack<Map<String, String>> escopos = new Stack<>();

    public SymbolTable() {
        entrarEscopo(); // escopo global
    }

    // ================= ESCOPO =================

    public void entrarEscopo() {
        escopos.push(new HashMap<>());
    }

    public void sairEscopo() {
        escopos.pop();
    }

    // ================= DECLARAÇÃO =================

    public void declarar(String nome, String tipo) {
        escopos.peek().put(nome, tipo);
    }

    public boolean existeNoEscopoAtual(String nome) {
        return escopos.peek().containsKey(nome);
    }

    // ================= CONSULTAS =================

    public boolean existe(String nome) {
        for (int i = escopos.size() - 1; i >= 0; i--) {
            if (escopos.get(i).containsKey(nome)) {
                return true;
            }
        }
        return false;
    }

    public String obterTipo(String nome) {
    for (int i = escopos.size() - 1; i >= 0; i--) {
        if (escopos.get(i).containsKey(nome)) {
            return escopos.get(i).get(nome);
        }
    }
    throw new SemanticException(
        "Erro semantico: Variavel '" + nome + "' nao declarada"
    );
}

}
