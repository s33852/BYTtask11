package ex6;

/*
Refactored elements:
- winner, suggestMove, the second constructor

Identified code smells:
- duplicated code
Refactoring techniques:
- extract methods: isWinningLine, isEmpty, findWinningMove, findFirstEmptyCell.
*/
public class TicTacToe {
	private static final char EMPTY = '-';
	private static final int BOARD_SIZE = 9;
	private static final int NO_MOVE = -1;

	private static final int[][] WINNING_LINES = {
			{0, 1, 2}, {3, 4, 5}, {6, 7, 8},
			{0, 3, 6}, {1, 4, 7}, {2, 5, 8},
			{0, 4, 8}, {2, 4, 6}
	};

	public StringBuffer board;

	public TicTacToe(String s) {
		board = new StringBuffer(s);
	}

	public TicTacToe(String s, int position, char player) {
		this(s);
		board.setCharAt(position, player);
	}

	public int suggestMove(char player) {
		int winningMove = findWinningMove(player);
		return winningMove != NO_MOVE ? winningMove : findFirstEmptyCell();
	}

	public TicTacToe makeMove(int i, char player) {
		return new TicTacToe(board.toString(), i, player);
	}

	public char winner() {
		for (int[] line : WINNING_LINES) {
			if (isWinningLine(line)) {
				return board.charAt(line[0]);
			}
		}
		return EMPTY;
	}

	private int findWinningMove(char player) {
		for (int i = 0; i < BOARD_SIZE; i++) {
			if (isEmpty(i) && makeMove(i, player).winner() == player) {
				return i;
			}
		}
		return NO_MOVE;
	}

	private int findFirstEmptyCell() {
		for (int i = 0; i < BOARD_SIZE; i++) {
			if (isEmpty(i)) {
				return i;
			}
		}
		return NO_MOVE;
	}

	private boolean isWinningLine(int[] line) {
		char first = board.charAt(line[0]);
		return first != EMPTY
				&& board.charAt(line[1]) == first
				&& board.charAt(line[2]) == first;
	}

	private boolean isEmpty(int position) {
		return board.charAt(position) == EMPTY;
	}
}