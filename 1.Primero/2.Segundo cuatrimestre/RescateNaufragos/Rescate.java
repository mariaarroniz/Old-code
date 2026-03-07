class Rescate {

    private Tablero tablero;
    private Jugador jugador;
    private Soldaditos soldaditos;
    private int turn;
    private final int MAX_TURNS;

    public Rescate() {
        tablero = new Tablero();
        jugador = new Jugador();
        turn = 0;
        MAX_TURNS = 49;
    }

    public void play(){
        tablero.placeSoldaditos();
        do{
            turn++;
            tablero.show();
            jugador.chooses();
            tablero.update();
        }while(turn <= MAX_TURNS || !soldaditos.rescatados());
    }

    public static void main(String[] args) {
        Rescate rescate = new Rescate();
        rescate.play();
    }

}
