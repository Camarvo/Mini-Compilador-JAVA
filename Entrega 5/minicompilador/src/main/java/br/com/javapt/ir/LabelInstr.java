package br.com.javapt.ir;

public class LabelInstr extends Instruction {

    public final String label;

    public LabelInstr(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label + ":";
    }
}
