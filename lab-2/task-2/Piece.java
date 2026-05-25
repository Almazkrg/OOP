public abstract class Piece {
    public Position a;
    public boolean isWhite;
    public char symbol;
    public boolean hasMoved = false;

    public Piece(Position a, boolean isWhite) {
        this.a = a;
        this.isWhite = isWhite;
    }

    public abstract boolean isLegalMove(Position b);
    
    public abstract Piece copy(); 
}