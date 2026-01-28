package br.com.javapt.ir;

public class BinaryInstr extends Instruction {

    public final String result;
    public final String left;
    public final String operator;
    public final String right;

    public BinaryInstr(String result, String left, String operator, String right) {
        this.result = result;
        this.left = left;
        this.operator = operator;
        this.right = right;
    }

    @Override
    public String toString() {
        return result + " = " + left + " " + operator + " " + right;
    }
}
