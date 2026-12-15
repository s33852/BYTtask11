package ex3;
/*
Refactored elements:
-the evaluate method

Identified code smells:
-repeated switches

refactoring techniques:
creating enums
*/
public class Expression {
	private Operator operator;
	private Expression left;
	private Expression right;
	private int constant;

	public Expression(int constant) {
		this.constant = constant;
	}

	public Expression(char op, Expression left, Expression right) {
		this.operator = Operator.fromSymbol(op);
		this.left = left;
		this.right = right;
	}

	public int evaluate() {
		if (operator == null) {
			return constant;
		}
		return operator.apply(left.evaluate(), right.evaluate());
	}
}
