public class King extends Piece {
    public King(Position a, boolean isWhite) {
        super(a, isWhite);
        symbol = isWhite ? 'K' : 'k';
    }

    public boolean isLegalMove(Position b) {
        return Math.abs(this.a.x - b.x) <= 1 && Math.abs(this.a.y - b.y) <= 1;
    }
    

    public Piece copy() {
        King copy = new King(new Position(this.a.x, this.a.y), this.isWhite);
        copy.hasMoved = this.hasMoved;
        return copy;
    }
    
}