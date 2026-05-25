public class Queen extends Piece {
    public Queen(Position a, boolean isWhite) {
        super(a, isWhite);
        symbol = isWhite ? 'Q' : 'q';
    }

    @Override
    public boolean isLegalMove(Position b) {
        boolean isRookMove = this.a.x == b.x || this.a.y == b.y;
        boolean isBishopMove = Math.abs(this.a.x - b.x) == Math.abs(this.a.y - b.y);
        return isRookMove || isBishopMove;
    }
    
    @Override
    public Piece copy() {
        Queen copy = new Queen(new Position(this.a.x, this.a.y), this.isWhite);
        copy.hasMoved = this.hasMoved;
        return copy;
    }
    
}