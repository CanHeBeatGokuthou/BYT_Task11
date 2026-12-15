package ex6;

public class TicTacToe {

	private static final int BOARD_SIZE = 9;
	private static final char EMPTY = '-';

	private static final int[][] WINNING_LINES = {
			{ 0, 1, 2 }, { 3, 4, 5 }, { 6, 7, 8 }, // wiersze
			{ 0, 3, 6 }, { 1, 4, 7 }, { 2, 5, 8 }, // kolumny
			{ 0, 4, 8 }, { 2, 4, 6 }              // przekątne
	};

	private String board;

	public TicTacToe(String board) {
		if (board == null || board.length() != BOARD_SIZE) {
			throw new IllegalArgumentException("Board must be a non-null 9-character string");
		}
		this.board = board;
	}

	public TicTacToe(String board, int position, char player) {
		this(board);
		if (position < 0 || position >= BOARD_SIZE) {
			throw new IndexOutOfBoundsException("Position out of range: " + position);
		}
		char[] chars = this.board.toCharArray();
		chars[position] = player;
		this.board = new String(chars);
	}

	public String getBoard() {
		return board;
	}

	public int suggestMove(char player) {
		int winningMove = findWinningMove(player);
		if (winningMove != -1) {
			return winningMove;
		}
		return findFirstEmptyPosition();
	}

	public TicTacToe makeMove(int position, char player) {
		return new TicTacToe(board, position, player);
	}

	public char winner() {
		for (int[] line : WINNING_LINES) {
			char first = board.charAt(line[0]);
			if (first != EMPTY && first == board.charAt(line[1]) && first == board.charAt(line[2])) {
				return first;
			}
		}
		return EMPTY;
	}

	private int findWinningMove(char player) {
		for (int i = 0; i < BOARD_SIZE; i++) {
			if (board.charAt(i) == EMPTY && makeMove(i, player).winner() == player) {
				return i;
			}
		}
		return -1;
	}

	private int findFirstEmptyPosition() {
		for (int i = 0; i < BOARD_SIZE; i++) {
			if (board.charAt(i) == EMPTY) {
				return i;
			}
		}
		return -1;
	}
}