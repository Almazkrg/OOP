public class Rook extends Piece {
	public Rook(Position a, boolean isWhite){
		super(a, isWhite); symbol = isWhite ? 'R' : 'r'; 
	}
	
    public boolean isLegalMove(Position b){
    	return a.x == b.x || a.y == b.y; 
    }
        
    public Piece copy() {
        Rook copy = new Rook(new Position(this.a.x, this.a.y), this.isWhite);
        copy.hasMoved = this.hasMoved;
        return copy;
    }
    
}