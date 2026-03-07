import java.util.Scanner;

class GuacamoleGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int turn = 0;
        final int GAME_ENDS = 15;
        boolean isPlaying = true;
        final int MAX_PLACES = 16;
        final int MIN_PLACES = 1;
        int guesses = 0;

        do {
            turn++;

            int placeMole = (int) (Math.random() * (MAX_PLACES - MIN_PLACES) + MIN_PLACES);

            System.out.println("Golpe (entre 1 y 16): ");
            int hit = scanner.nextInt();

            if (placeMole == hit) {
                guesses++;
            }

            printGame();
            
            if (turn == GAME_ENDS) {
                isPlaying = !isPlaying;
            }
        } while (isPlaying);
        
        public static void printGame(){
           
            System.out.println("Golpe en [" + hit + "] / Monigote en [" + placeMole + "]");
            
        }
    }
}