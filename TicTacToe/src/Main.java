//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Player player1 = new Player("abhishek", Symbol.X);
    Player player2 = new Player("ashima",Symbol.O );

    Game game = new Game(player1,player2);

    game.start();
}
