package br.com.javapt.ir;

public class GotoInstr extends Instruction {

    private final String label;

    public GotoInstr(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return "va_para " + label;
    }
}
