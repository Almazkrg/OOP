public class Knight extends Piece {
    public Knight(Position a, boolean isWhite) {
        super(a, isWhite);
        symbol = isWhite ? 'N' : 'n';
    }

    
    public boolean isLegalMove(Position b) {
        int dx = Math.abs(this.a.x - b.x);
        int dy = Math.abs(this.a.y - b.y);
        return (dx == 1 && dy == 2) || (dx == 2 && dy == 1);
    }

    public Piece copy() {
        Knight copy = new Knight(new Position(this.a.x, this.a.y), this.isWhite);
        copy.hasMoved = this.hasMoved;
        return copy;
    }


}