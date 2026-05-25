import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Board board = new Board();
        Scanner sc = new Scanner(System.in);
        boolean whiteTurn = true;

        System.out.println("=== ШАХМАТЫ PRO ===");
        System.out.println("Правила: KILL OR DIE");
        System.out.println("Формат хода: e2 e4 (или 'exit' для выхода)");

        while (true) {
            board.drawBoard();

            if (board.isInCheck(whiteTurn)) {
                if (board.isCheckmate(whiteTurn)) {
                    System.out.println("\n!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
                    System.out.println("МАТ! Победили " + (whiteTurn ? "ЧЕРНЫЕ" : "БЕЛЫЕ") + "!");
                    System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
                    break;
                }
                System.out.println(">>> ВНИМАНИЕ: ВАШЕМУ КОРОЛЮ ШАХ!");
            }

            System.out.print("Ход " + (whiteTurn ? "БЕЛЫХ" : "ЧЕРНЫХ") + ": ");
            String input = sc.nextLine().trim().toLowerCase();

            if (input.equals("exit") || input.equals("quit")) {
                System.out.println("Игра завершена пользователем.");
                break;
            }

            if (!input.matches("[a-h][1-8]\\s[a-h][1-8]")) {
                System.out.println("Ошибка: Неверный формат! Введите, например: e2 e4");
                continue;
            }

            int fromX = input.charAt(0) - 'a';
            int fromY = input.charAt(1) - '1';
            int toX = input.charAt(3) - 'a';
            int toY = input.charAt(4) - '1';

            Position from = new Position(fromX, fromY);
            Position to = new Position(toX, toY);

         
            String result = board.tryMove(from, to, whiteTurn);

            if (result.equals("ok")) {
                checkPromotion(board, to, sc);
                whiteTurn = !whiteTurn;
            } else {
                System.out.println("ОШИБКА: " + result);
            }
        }
        sc.close();
    }

    

    private static void checkPromotion(Board b, Position to, Scanner sc) {
        Piece p = b.grid[to.x][to.y];
        if (p instanceof Pawn && (to.y == 0 || to.y == 7)) {
            System.out.println("ПЕШКА ДОСТИГЛА КРАЯ! Выберите фигуру:");
            System.out.println("Q - Ферзь, R - Ладья, B - Слон, N - Конь");
            
            boolean validChoice = false;
            while (!validChoice) {
                System.out.print("Ваш выбор: ");
                String choice = sc.nextLine().trim().toUpperCase();
                
                switch (choice) {
                    case "Q": b.grid[to.x][to.y] = new Queen(to, p.isWhite); validChoice = true; break;
                    case "R": b.grid[to.x][to.y] = new Rook(to, p.isWhite); validChoice = true; break;
                    case "B": b.grid[to.x][to.y] = new Bishop(to, p.isWhite); validChoice = true; break;
                    case "N": b.grid[to.x][to.y] = new Knight(to, p.isWhite); validChoice = true; break;
                    default: System.out.println("Неверный выбор. Введите Q, R, B или N.");
                }
            }
            System.out.println("Пешка успешно превращена!");
        }
    }
}