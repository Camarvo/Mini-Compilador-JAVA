package br.com.javapt;

import br.com.javapt.lexico.*;
import br.com.javapt.parser.*;
import br.com.javapt.ast.*;
import br.com.javapt.semantico.*;
import br.com.javapt.ir.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        if (args.length < 1 || args.length > 2) {
            System.out.println("Uso correto:");
            System.out.println("java -jar minicompilador.jar <arquivo.pj> [--debug]");
            return;
        }

        boolean debug = args.length == 2 && args[1].equals("--debug");

        try {
            // ================= LEITURA DO ARQUIVO =================
            Path caminho = Path.of(args[0]);
            String codigoFonte = Files.readString(caminho);

            // ================= ANÁLISE LÉXICA =================
            Scanner scanner = new Scanner(codigoFonte);
            List<Token> tokens = scanner.scan();

            // ================= ANÁLISE SINTÁTICA =================
            Parser parser = new Parser(tokens);
            Program program = parser.parse();

            // ================= ANÁLISE SEMÂNTICA =================
            SemanticAnalyzer semanticAnalyzer = new SemanticAnalyzer();
            semanticAnalyzer.analisar(program);

            // ================= GERAÇÃO DE CÓDIGO INTERMEDIÁRIO =================
            CodeGenerator codeGenerator = new CodeGenerator();
            List<Instruction> ir = codeGenerator.generate(program);

            // ================= SAÍDA =================
            if (debug) {
                imprimirModoDebug(ir);
            } else {
                imprimirModoUsuario();
            }

            System.out.println("\nCompilacao concluida com sucesso!");

        }
        catch (ParseException | SemanticException e) {
            System.err.println(e.getMessage());
        }
        catch (RuntimeException e) {
            System.err.println("Erro: " + e.getMessage());
        }
        catch (Exception e) {
            System.err.println("Erro inesperado:");
            e.printStackTrace();
        }
    }

    // ================= SAÍDA TÉCNICA =================

    private static void imprimirModoDebug(List<Instruction> ir) {
        System.out.println("=== Codigo Intermediario (Three-Address Code) ===\n");
        for (Instruction instr : ir) {
            System.out.println(instr);
        }
    }

    // ================= SAÍDA AMIGÁVEL =================

    private static void imprimirModoUsuario() {
        System.out.println("================================");
        System.out.println(" RESULTADO DA COMPILACAO");
        System.out.println("================================\n");

        System.out.println("✔ Codigo analisado com sucesso.");
        System.out.println("✔ Nenhum erro léxico encontrado.");
        System.out.println("✔ Nenhum erro sintático encontrado.");
        System.out.println("✔ Nenhum erro semântico encontrado.\n");

        System.out.println("! Este compilador gera codigo intermediario.");
        System.out.println("! O programa nao e executado.\n");

        System.out.println("Para visualizar o processo interno, utilize:");
        System.out.println("java -jar minicompilador.jar <arquivo.pj> --debug");
    }
}
