package br.com.javapt.ir;

public class AssignInstr extends Instruction {

    public final String target;
    public final String value;

    public AssignInstr(String target, String value) {
        this.target = target;
        this.value = value;
    }

    @Override
    public String toString() {
        return target + " = " + value;
    }
}
