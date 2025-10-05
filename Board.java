import java.util.ArrayList;

public class Board {
    
    public static final int WIDTH = 8;
    public static final int HEIGHT = 8;
    private ArrayList<Piece> pieces;

    /**
     * constructor.
     */
    public Board() {
        pieces = new ArrayList<>();
    }

    public boolean validate(int x, int y) {
        return x >= 1 && x <= WIDTH && y >= 1 && y <= HEIGHT;
    }

    /**
     * them quan vao ban co.
     */
    public void addPiece(Piece piece) {
        int xx = piece.getCoordinatesX();
        int yy = piece.getCoordinatesY();
        if (!validate(xx, yy)) {
            return;
        }
        for (int i = 0; i < pieces.size(); i++) {
            if (xx == pieces.get(i).getCoordinatesX() 
            && yy == pieces.get(i).getCoordinatesY()) {
                return;
            }
        }
        pieces.add(piece);
    }

    /**
     * o nay co quan gì hoac ko.
     */
    public Piece getAt(int x, int y) {
        for (int i = 0; i < pieces.size(); i++) {
            if (x == pieces.get(i).getCoordinatesX() 
            && y == pieces.get(i).getCoordinatesY()) {
                return pieces.get(i);
            }
        }
        return null;
    }

    /**
     * xoa quan tai o nay.
     */
    public void removeAt(int x, int y) {
        for (int i = 0; i < pieces.size(); i++) {
            if (x == pieces.get(i).getCoordinatesX() 
            && y == pieces.get(i).getCoordinatesY()) {
                pieces.remove(i);
            }
        }
    }

    public ArrayList<Piece> getPieces() {
        return pieces;
    }

    public void setPieces(ArrayList<Piece> pieces) {
        this.pieces = pieces;
    }
}
