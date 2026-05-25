public class Board {
    Piece[][] grid = new Piece[8][8];
    public Position lastPawnDoubleMove = null;

    public Board() {
    	setupBoard();
    }
    public Board(Board other) {
        for (int x = 0; x < 8; x++)
            for (int y = 0; y < 8; y++)
                if (other.grid[x][y] != null) this.grid[x][y] = other.grid[x][y].copy();
        this.lastPawnDoubleMove = other.lastPawnDoubleMove;
    }
    
    
    private void setupBoard(){
    	for(int i = 0; i < 8; i++) {
    		grid[i][1] = new Pawn(new Position(i,1), true);
    		grid[i][6] = new Pawn(new Position(i,6), false);
    	}
    	setupRow(0,true);
    	setupRow(7,false);
    	
    } 
    
    private void setupRow(int y, boolean isWhite) {
    	grid[0][y] = new Rook(new Position(0,y),isWhite);
    	grid[1][y] = new Knight(new Position(1,y),isWhite);
    	grid[2][y] = new Bishop(new Position(2,y),isWhite);
    	grid[3][y] = new Queen(new Position(3,y),isWhite);
    	grid[4][y] = new King(new Position(4,y),isWhite);
    	grid[5][y] = new Bishop(new Position(5,y),isWhite);
    	grid[6][y] = new Knight(new Position(6,y),isWhite);
    	grid[7][y] = new Rook(new Position(7,y),isWhite);
    	
    }
    
    
    
    public Position findKing(boolean white) {
        for (int x = 0; x < 8; x++)
            for (int y = 0; y < 8; y++)
                if (grid[x][y] instanceof King && grid[x][y].isWhite == white) return new Position(x, y);
        return null;
    }

    public void drawBoard() {
        System.out.println("\n    a b c d e f g h");
        System.out.println("  -------------------");
        for (int y = 7; y >= 0; y--) {
            System.out.print((y + 1) + " | ");
            for (int x = 0; x < 8; x++) {
                Piece p = grid[x][y];
                if (p == null) {
                    System.out.print(". "); 
                } else {
                    System.out.print(p.symbol + " ");
                }
            }
            System.out.println("| " + (y + 1));
        }
        System.out.println("  -------------------");
        System.out.println("    a b c d e f g h\n");
    }


    private boolean isPathClear(Position from, Position to, Piece piece) {
        if (piece instanceof Knight) return true; 

        int dx = Integer.compare(to.x, from.x);
        int dy = Integer.compare(to.y, from.y);
        
        int currX = from.x + dx;
        int currY = from.y + dy;
        
        while (currX != to.x || currY != to.y) {
            if (grid[currX][currY] != null) return false;
            currX += dx;
            currY += dy;
        }
        return true;
    }

    public boolean movePiece(Position from, Position to, boolean whiteTurn) {
        Piece piece = grid[from.x][from.y];

        if (piece == null) {
            System.out.println("Ошибка: Клетка пуста.");
            return false;
        }
        if (piece.isWhite != whiteTurn) {
            System.out.println("Ошибка: Сейчас не ваш ход.");
            return false;
        }
        if (from.equals(to)) return false;
        
        Piece target = grid[to.x][to.y];
        if (target != null && target.isWhite == piece.isWhite) {
            System.out.println("Ошибка: Нельзя рубить свою фигуру.");
            return false;
        }

        if (!piece.isLegalMove(to)) {
            System.out.println("Ошибка: Фигура так не ходит.");
            return false;
        }
        
        if (piece instanceof Pawn) {
            if (from.x != to.x && target == null) {
                System.out.println("Ошибка: Пешка рубит по диагонали только врагов.");
                return false;
            }
            if (from.x == to.x && target != null) {
                System.out.println("Ошибка: Пешка не может рубить прямо.");
                return false;
            }
        }

        if (!isPathClear(from, to, piece)) {
            System.out.println("Ошибка: Путь заблокирован.");
            return false;
        }

        grid[to.x][to.y] = piece;
        grid[from.x][from.y] = null;
        piece.a = to;

        if (piece instanceof Pawn && (to.y == 0 || to.y == 7)) {
            System.out.println("Пешка превращается в Ферзя!");
            grid[to.x][to.y] = new Queen(new Position(to.x, to.y), piece.isWhite);
        }

        if (target instanceof King) {
            System.out.println("КОРОЛЬ ПОВЕРЖЕН! Победили " + (whiteTurn ? "Белые" : "Черные") + "!");
            System.exit(0);
        }

        return true;
    }
    
    
    public boolean isAttacked(Position pos, boolean attackerIsWhite) {
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece p = grid[x][y];
                if (p != null && p.isWhite == attackerIsWhite) {
                    if (p.isLegalMove(pos) && isPathClear(p.a, pos)) return true;
                }
            }
        }
        return false;
    }
    
    public boolean isInCheck(boolean white) {
        return isAttacked(findKing(white), !white);
    }
    
    
    public boolean isPathClear(Position from, Position to) {
        if (grid[from.x][from.y] instanceof Knight) return true;
        int dx = Integer.compare(to.x, from.x);
        int dy = Integer.compare(to.y, from.y);
        int curX = from.x + dx, curY = from.y + dy;
        while (curX != to.x || curY != to.y) {
            if (grid[curX][curY] != null) return false;
            curX += dx; curY += dy;
        }
        return true;
    }
    
    
    public String tryMove(Position from, Position to, boolean whiteTurn) {
        Piece p = grid[from.x][from.y];
        if (p == null || p.isWhite != whiteTurn) return "Invalid selection";

        if (p instanceof King && Math.abs(to.x - from.x) == 2 && from.y == to.y) {
            return handleCastling(p, to) ? "ok" : "Invalid castling";
        }

        if (p instanceof Pawn && to.equals(lastPawnDoubleMove)) {
             executeEnPassant(from, to);
             return "ok";
        }

        if (!p.isLegalMove(to) || !isPathClear(from, to)) return "Illegal move geometry";
        
        if (grid[to.x][to.y] != null && grid[to.x][to.y].isWhite == p.isWhite) return "Can't take own piece";

      
        Board nextState = new Board(this);
        nextState.grid[to.x][to.y] = nextState.grid[from.x][from.y];
        nextState.grid[from.x][from.y] = null;
        nextState.grid[to.x][to.y].a = to;
        if (nextState.isInCheck(whiteTurn)) return "King would be in check";

        executeMove(from, to);
        return "ok";
    }
    
    
    private void executeMove(Position from, Position to) {
        Piece p = grid[from.x][from.y];
        
        lastPawnDoubleMove = null;
        if (p instanceof Pawn && Math.abs(to.y - from.y) == 2) {
            lastPawnDoubleMove = new Position(from.x, (from.y + to.y) / 2);
        }

        grid[to.x][to.y] = p;
        grid[from.x][from.y] = null;
        p.a = to;
        p.hasMoved = true;
    }
    
    
    private boolean handleCastling(Piece king, Position to) {
        if (king.hasMoved || isInCheck(king.isWhite)) return false;
        int rookX = (to.x > king.a.x) ? 7 : 0;
        Piece rook = grid[rookX][king.a.y];
        if (!(rook instanceof Rook) || rook.hasMoved || !isPathClear(king.a, new Position(rookX, king.a.y))) return false;
        
        int step = (to.x > king.a.x) ? 1 : -1;
        if (isAttacked(new Position(king.a.x + step, king.a.y), !king.isWhite)) return false;

        executeMove(king.a, to);
        executeMove(new Position(rookX, king.a.y), new Position(to.x - step, king.a.y));
        return true;
    }
    
    private void executeEnPassant(Position from, Position to) {
        Piece p = grid[from.x][from.y];
        grid[to.x][from.y] = null; 
        grid[to.x][to.y] = p;
        grid[from.x][from.y] = null;
        p.a = to;
    }
    
    
    public boolean isCheckmate(boolean white) {
        if (!isInCheck(white)) return false;
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece p = grid[x][y];
                if (p != null && p.isWhite == white) {
                    for (int tx = 0; tx < 8; tx++) {
                        for (int ty = 0; ty < 8; ty++) {
                            if (tryMoveSimulation(new Position(x, y), new Position(tx, ty), white)) return false;
                        }
                    }
                }
            }
        }
        return true;
    }
    
    
    private boolean tryMoveSimulation(Position from, Position to, boolean turn) {
        Piece p = grid[from.x][from.y];
        if (!p.isLegalMove(to) || !isPathClear(from, to)) return false;
        if (grid[to.x][to.y] != null && grid[to.x][to.y].isWhite == turn) return false;

        Board sim = new Board(this);
        sim.grid[to.x][to.y] = sim.grid[from.x][from.y];
        sim.grid[from.x][from.y] = null;
        if (sim.isInCheck(turn)) return false;
        return true;
    }
    
}