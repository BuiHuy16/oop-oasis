import java.util.ArrayList;

public class Game {
    
    private Board board;
    private ArrayList<Move> moveHistory;

    /**
     * constructor.
     */
    public Game(Board board) {
        this.board = board;
        moveHistory = new ArrayList<>();
    }

    /**
     * di chuyen quan co.
     */
    public void movePiece(Piece piece, int x, int y) {
        if (piece.canMove(board, x, y)) {
            if (board.getAt(x, y) != null) {
                Move move = new Move(piece.getCoordinatesX(), x,
                 piece.getCoordinatesY(), y, piece, board.getAt(x, y));
                moveHistory.add(move);
                board.removeAt(x, y);
                board.removeAt(piece.getCoordinatesX(), piece.getCoordinatesY());
                piece.setCoordinatesX(x);
                piece.setCoordinatesY(y);
                board.addPiece(piece);
            } else {
                Move move = new Move(piece.getCoordinatesX(), x,
                 piece.getCoordinatesY(), y, piece);
                moveHistory.add(move);
                board.removeAt(piece.getCoordinatesX(), piece.getCoordinatesY());
                piece.setCoordinatesX(x);
                piece.setCoordinatesY(y);
                board.addPiece(piece);
            }
            
        }
    }

    public Board getBoard() {
        return board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public ArrayList<Move> getMoveHistory() {
        return moveHistory;
    }
}
