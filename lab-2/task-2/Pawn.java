public class Pawn extends Piece {
    public Pawn(Position a, boolean isWhite) {
        super(a, isWhite);
        symbol = isWhite ? 'P' : 'p';
    }

    public boolean isLegalMove(Position b) {
        int dir = isWhite ? 1 : -1; 
        int startY = isWhite ? 1 : 6;

        if (this.a.x == b.x) {
            if (b.y == this.a.y + dir) return true;
            if (this.a.y == startY && b.y == this.a.y + 2 * dir) return true;
        } else if (Math.abs(this.a.x - b.x) == 1 && b.y == this.a.y + dir) {
            return true; 
        }
        return false;
    }	
    
    public Piece copy() {
        Pawn copy = new Pawn(new Position(this.a.x, this.a.y), this.isWhite);
        copy.hasMoved = this.hasMoved;
        return copy;
    }
    
}