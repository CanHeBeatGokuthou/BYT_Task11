package ex3;

public class Expression {

	private final ExpressionNode node;

	public Expression(int constant) {
		this.node = new ConstantNode(constant);
	}

	public Expression(char op, Expression left, Expression right) {
		if (left == null || right == null) {
			throw new IllegalArgumentException("Operands cannot be null");
		}
		this.node = createBinaryNode(op, left, right);
	}

	public int evaluate() {
		return node.evaluate();
	}

	private static ExpressionNode createBinaryNode(char op, Expression left, Expression right) {
		return switch (op) {
			case '+' -> new BinaryNode(left, right, (a, b) -> a + b);
			case '-' -> new BinaryNode(left, right, (a, b) -> a - b);
			case '*' -> new BinaryNode(left, right, (a, b) -> a * b);
			case '/' -> new BinaryNode(left, right, (a, b) -> a / b);
			default -> throw new IllegalArgumentException("Unsupported operator: " + op);
		};
	}

	@FunctionalInterface
	private interface IntBinaryOperator {
		int apply(int left, int right);
	}

	private interface ExpressionNode {
		int evaluate();
	}

	private record ConstantNode(int value) implements ExpressionNode {
		@Override
		public int evaluate() {
			return value;
		}
	}

	private record BinaryNode(
			Expression left,
			Expression right,
			IntBinaryOperator operator
	) implements ExpressionNode {
		@Override
		public int evaluate() {
			return operator.apply(left.evaluate(), right.evaluate());
		}
	}
}
