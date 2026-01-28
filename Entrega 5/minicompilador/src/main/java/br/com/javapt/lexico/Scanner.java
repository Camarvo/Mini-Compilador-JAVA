package br.com.javapt.lexico;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.*;

public class Scanner {
    private final String fonte;
    private final List<Token> tokens = new ArrayList<>();
    private int inicio = 0;
    private int atual = 0;
    private int linha = 1;

    private static final Map<String, TipoToken> reservadas = new HashMap<>();
    static {
        reservadas.put("programa", TipoToken.PROGRAMA);
        reservadas.put("inteiro", TipoToken.INTEIRO);
        reservadas.put("decimal", TipoToken.DECIMAL);
        reservadas.put("texto", TipoToken.TEXTO);
        reservadas.put("se", TipoToken.SE);
        reservadas.put("senao", TipoToken.SENAO);
        reservadas.put("enquanto", TipoToken.ENQUANTO);
        reservadas.put("ler", TipoToken.LER);
        reservadas.put("escrever", TipoToken.ESCREVER);
        reservadas.put("e", TipoToken.E);
        reservadas.put("ou", TipoToken.OU);
        reservadas.put("nao", TipoToken.NAO);
    }

    public Scanner(String fonte) {
        this.fonte = fonte;
    }

    public static Scanner fromFile(Path caminho) throws IOException {
        return new Scanner(Files.readString(caminho));
    }

    public List<Token> scan() {
        while (atual < fonte.length()) {
            inicio = atual;
            scanToken();
        }
        tokens.add(new Token(TipoToken.EOF, "", null, linha));
        return tokens;
    }

    private void scanToken() {
        char c = advance();
        switch (c) {
            case '(' -> addToken(TipoToken.ABRE_PARENTESES);
            case ')' -> addToken(TipoToken.FECHA_PARENTESES);
            case '{' -> addToken(TipoToken.ABRE_CHAVES);
            case '}' -> addToken(TipoToken.FECHA_CHAVES);
            case ';' -> addToken(TipoToken.PONTO_VIRGULA);
            case ',' -> addToken(TipoToken.VIRGULA);
            case '+' -> addToken(TipoToken.MAIS);
            case '-' -> addToken(TipoToken.MENOS);
            case '*' -> addToken(TipoToken.MULT);
            case '/' -> {
                if (match('/')) {
                    while (peek() != '\n' && !isAtEnd()) advance();
                } else {
                    addToken(TipoToken.DIV);
                }
            }
            case '=' -> addToken(match('=') ? TipoToken.IGUAL_IGUAL : TipoToken.IGUAL);
            case '!' -> addToken(match('=') ? TipoToken.DIFERENTE : null);
            case '>' -> addToken(match('=') ? TipoToken.MAIOR_IGUAL : TipoToken.MAIOR);
            case '<' -> addToken(match('=') ? TipoToken.MENOR_IGUAL : TipoToken.MENOR);
            case ' ' , '\r' , '\t' -> {}
            case '\n' -> linha++;
            case '"' -> string();
            default -> {
                if (isDigit(c)) numero();
                else if (isAlpha(c)) identificador();
            }
        }
    }

    private void identificador() {
        while (isAlphaNumeric(peek())) advance();
        String texto = fonte.substring(inicio, atual);
        TipoToken tipo = reservadas.getOrDefault(texto, TipoToken.IDENTIFICADOR);
        addToken(tipo);
    }

    private void numero() {
    boolean temVirgula = false;

    while (!isAtEnd()) {
        char c = peek();

        if (isDigit(c)) {
            advance();
        }
        else if (c == ',' && !temVirgula) {
            temVirgula = true;
            advance(); // consome a vírgula
        }
        else {
            break;
        }
    }

    String lexema = fonte.substring(inicio, atual);

    // conversão vírgula -> ponto (uso interno)
    String valorConvertido = lexema.replace(',', '.');

    if (temVirgula) {
        addToken(TipoToken.NUM_DEC, Double.parseDouble(valorConvertido));
    } else {
        addToken(TipoToken.NUM_INT, Integer.parseInt(valorConvertido));
    }
}


    private void string() {
        while (peek() != '"' && !isAtEnd()) {
            if (peek() == '\n') linha++;
            advance();
        }
        advance();
        String valor = fonte.substring(inicio + 1, atual - 1);
        addToken(TipoToken.STRING_LITERAL, valor);
    }

    private boolean isAtEnd() {
        return atual >= fonte.length();
    }

    private char advance() {
        return fonte.charAt(atual++);
    }

    private boolean match(char expected) {
        if (isAtEnd() || fonte.charAt(atual) != expected) return false;
        atual++;
        return true;
    }

    private char peek() {
        return isAtEnd() ? '\0' : fonte.charAt(atual);
    }

    private boolean isDigit(char c) {
        return c >= '0' && c <= '9';
    }

    private boolean isAlpha(char c) {
        return (c >= 'a' && c <= 'z') ||
               (c >= 'A' && c <= 'Z') || c == '_';
    }

    private boolean isAlphaNumeric(char c) {
        return isAlpha(c) || isDigit(c);
    }

    private void addToken(TipoToken tipo) {
        addToken(tipo, null);
    }

    private void addToken(TipoToken tipo, Object literal) {
        if (tipo == null) return;
        String texto = fonte.substring(inicio, atual);
        tokens.add(new Token(tipo, texto, literal, linha));
    }
}