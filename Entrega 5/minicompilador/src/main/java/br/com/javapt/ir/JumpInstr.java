package br.com.javapt.ir;

public class JumpInstr extends Instruction {

    private final String condition;
    private final String label;
    private final boolean jumpIfTrue;

    public JumpInstr(String condition, String label, boolean jumpIfTrue) {
        this.condition = condition;
        this.label = label;
        this.jumpIfTrue = jumpIfTrue;
    }

    @Override
    public String toString() {
        if (jumpIfTrue) {
            return "se_verdadeiro " + condition + " va_para " + label;
        } else {
            return "se_falso " + condition + " va_para " + label;
        }
    }
}
