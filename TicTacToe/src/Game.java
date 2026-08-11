import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Game {
    private GameStatus gameStatus;
    private final List<Player> players;
    private int currentPlayerIdx;
    private final Board board;

    public Game(Player player1, Player player2){
        board = new Board();

        players = new ArrayList<>();
        players.add(player2);
        players.add(player1);

        currentPlayerIdx = 0;
        gameStatus = GameStatus.In_PROGRESS;
    }

    public void start(){
        Scanner scanner = new Scanner(System.in);

        while(gameStatus == GameStatus.In_PROGRESS){
            Player currentPlayer = players.get(currentPlayerIdx);
            board.display();

            System.out.println(currentPlayer.getName() + "'s Turn");
            System.out.println("Row : ");
            int row = scanner.nextInt();

            System.out.println("Col : ");
            int col = scanner.nextInt();

            if(!board.isValidMove(row,col)){
                System.out.println("Invalid Move");
                continue;
            }

            board.placeSymbol(row,col,currentPlayer.getSymbol());

            if(board.checkWinner()){
                board.display();
                System.out.println(currentPlayer.getName() + "wins!");
                gameStatus = GameStatus.WIN;
                break;
            }

            if(board.isBoardFull()){
                board.display();
                System.out.println("Game Draw");
                gameStatus = GameStatus.DRAW;
                break;
            }

            currentPlayerIdx = (currentPlayerIdx+1)%players.size();
        }
    }
}
