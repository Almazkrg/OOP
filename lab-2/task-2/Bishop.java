public class Bishop extends Piece {
    public Bishop(Position a, boolean isWhite) {
        super(a, isWhite);
        symbol = isWhite ? 'B' : 'b';
    }

    public boolean isLegalMove(Position b) {
        return Math.abs(this.a.x - b.x) == Math.abs(this.a.y - b.y);
    }
    
    public Piece copy() {
        Bishop copy = new Bishop(new Position(this.a.x, this.a.y), this.isWhite);
        copy.hasMoved = this.hasMoved;
        return copy;
    }
    
}