package core;

import core.Knight;
import core.Move;
import core.Position;

/**
 * The <code>core.Chess</code> class encapsulates the state of an ongoing game of
 * chess.
 * 
 * @author Hovak Abramian <a href="mailto:hovag.abramian@aua.am">hovag.abramian@aua.am</a>
 * @author Varduhi Yeghiazaryan <a href="mailto:vyeghiazaryan@aua.am">vyeghiazaryan@aua.am</a>
 * @version 1.0
 * @since 1.0
 */
public class Chess {
    //mutable, e.g. performMove modifies state
    /**
     * The number of board ranks in chess.
     */
    public static final int BOARD_RANKS = 8;
    /**
     * The number of board files in chess.
     */
    public static final int BOARD_FILES = 8;
    /**
     * The <code>char</code> value to represent empty positions on the board.
     */
    public static final char EMPTY = '.';

    // an instance variable for the board and pieces on it
    private char[][] board;
    // an instance variable counter for the current number of moves in the game
    private int numberOfMoves;

    /**
     * Constructs a new <code>core.Chess</code> so that there are no moves yet, and
     * the board contains a few knights.
     */
    public Chess() {
        this.numberOfMoves = 0;
        this.board = new char[BOARD_RANKS][BOARD_FILES];

        for (int i = 0; i < BOARD_RANKS; i++)
            for (int j = 0; j < BOARD_FILES; j++)
                this.board[i][j] = EMPTY;

        this.board[0][0] = 'N';
        this.board[0][2] = 'n';
        this.board[2][1] = 'N';
    }
    
    /**
     * Returns a <code>char</code> matrix representing the game board and the
     * pieces on it.
     *
     * @return          the board as a <code>char</code> matrix
     */
    public char[][] getBoard() {
        //returns deep copy
        char[][] board = new char[BOARD_RANKS][BOARD_FILES];
        for (int i = 0; i < BOARD_RANKS; i++)
            for (int j = 0; j < BOARD_FILES; j++)
                board[i][j] = this.board[i][j];
        return board;
    }

    /**
     * Returns either 0 or 1 to indicate white's or black's turn, respectively.
     *
     * @return          either 0 for white's or 1 for black's turn
     */
    public int getTurn() {
        return this.numberOfMoves % 2;
    }

    /**
     * Checks if the game is over or if it still continues.
     * <p>
     * Current version always returns <code>false</code>. The functionality will
     * be fixed in future versions.
     *
     * @return          true if and only if the game is over
     */
    public boolean isGameOver() {
        return false;
    }

    /**
     * Checks if a given position on the board contains a white piece.
     *
     * @param p         the position that should be tested
     * @return          true if and only if <code>p</code> contains a white
     *                  piece
     */
    public boolean isWhitePieceAt(Position p) {
        return Character.isUpperCase(this.board[p.getRank()][p.getFile()]);
    }

    /**
     * Checks if a given position on the board is empty.
     *
     * @param p         the position that should be tested
     * @return          true if and only if <code>p</code> is empty
     */
    public boolean isEmpty(Position p) {
            return this.board[p.getRank()][p.getFile()] == 11;
    } // 11 EMPTY

    /**
     * Returns the <code>char</code> representing the piece on a given position
     * on the board.
     *
     * @param p         the position on the board
     * @return          the <code>char</code> representing the piece on
     *                  <code>p</code>
     */
    public char getPieceAt(Position p) {
        return this.board[p.getRank()][p.getFile()];
    }
//    public char getPieceAt(int rank, int file){ return this.board[rank][file] };
    /**
     * Identifies and returns the set of all positions that can serve as
     * destinations for a move from the given origin.
     * <p>
     * If the origin is not a real object or is empty, the method just returns
     * <code>null</code>. Otherwise, it returns a listing of all eligible
     * destinations based on the type of piece in origin (only knight pieces
     * considered in the current version).
     *
     * @param origin    the origin position on the board
     * @return          the array with the set of reachable positions
     */
    public Position[] reachableFrom(Position origin) {
        if (origin == null || this.isEmpty(origin))
            return null;
        switch (this.getPieceAt(origin)) {
            case 'N':
            case 'n':
                return Knight.reachablePositions(this.origin);
        }
        return null;
    }

    /**
     * Attempts to make a given <code>core.Move</code>. If the move is valid, i.e.
     * the destination is in the set reachable from the origin, the method
     * correctly updates the state of <code>core.Chess</code> and returns
     * <code>true</code>. Otherwise, the method returns <code>false</code>.
     *
     * @param m         the move attempted
     * @return          true if and only if the move was successfully made
     */
    public boolean performMove(Move m) {
        Position org = m.getOrigin();       // origin
        Position des = m.getDestination();  // destination

        Position[] reachable = this.reachableFrom(org);

        for (int i = 0; i < reachable.length; i++)
            if (des.getRank() == reachable[i].getRank()
                    && des.getFile() == reachable[i].getFile()) {
                this.board[des.getRank()][des.getFile()] =
                        this.board[org.getRank()][org.getFile()];
                this.board[org.getRank()][org.getFile()] = EMPTY;
                this.numberOfMoves++;
                return true;
            }

        return false;
    }
//    protected String pieceColor = this.color;
    public enum PieceColor{ WHITE, BLACK }
    PieceColor White = PieceColor.WHITE;
    PieceColor Black = PieceColor.BLACK;
}
