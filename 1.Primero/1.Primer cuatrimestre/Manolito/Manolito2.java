
import java.util.Scanner;

class Manolito2 {

    static final int EJE_X = 0;
    static final int EJE_Y = 1;

    public static void main(String[] args) {

        int[][] livingRoom = {
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 }
        };

        int[] manolitoPosition = { 1, 2 };
        int movements = 0;

        boolean isDirty = true;

        do {
            movements++;
            moveManolito(manolitoPosition, livingRoom);
            cleanWorld(livingRoom, manolitoPosition);
            renderWorld(livingRoom, manolitoPosition, movements);
            isDirty = calculateIsDirty(livingRoom) == 0 ? false : true;
        
        } while (isDirty);

    }

    private static void moveManolito(int[] manolitoPosition, int[][] livingRoom) {

        System.out.println("w,a,s,d to move");
        String movimiento = new Scanner(System.in).nextLine();

        if (movimiento.equalsIgnoreCase("w")) {
            manolitoPosition[EJE_Y]--;
        } else if (movimiento.equalsIgnoreCase("s")) {
            manolitoPosition[EJE_Y]++;
        } else if (movimiento.equalsIgnoreCase("a")) {
            manolitoPosition[EJE_X]--;
        } else if (movimiento.equalsIgnoreCase("d")) {
            manolitoPosition[EJE_X]++;
        }
    }

    private static void cleanWorld(int[][] livingRoom, int[] manolitoPosition) {

        livingRoom[manolitoPosition[EJE_X]][manolitoPosition[EJE_Y]]--;

        if (livingRoom[manolitoPosition[EJE_X]][manolitoPosition[EJE_Y]] < 0) {
            livingRoom[manolitoPosition[EJE_X]][manolitoPosition[EJE_Y]] = 0;
        }
    }

    private static void renderWorld(int[][] livingRoom, int[] manolitoPosition, int movements) {

        final int MANOLITO_TILE = 5;
        cleanScreen();
        for (int row = 0; row < livingRoom.length; row++) {
            for (int column = 0; column < livingRoom[row].length; column++) {
                if (row == manolitoPosition[1] && column == manolitoPosition[0]) {
                    System.out.print(translateTiles(MANOLITO_TILE));
                } else {
                    System.out.print(translateTiles(livingRoom[row][column]));
                }

            }
            System.out.println();
        }
        printStats(livingRoom, manolitoPosition, movements);

    }

    private static void printStats(int[][] livingRoom, int[] manolitoPosition, int movements) {
        System.out.println("===".repeat(livingRoom[0].length));
        System.out.println("Mundo de [" + livingRoom[0].length + "]x[" + livingRoom.length + "]");
        System.out.print(
                "Aspiradora en [" + manolitoPosition[0] + "][" + manolitoPosition[1] + "] / Pasos: " + movements);
        System.out.println(
                "/ Suciedad detectada " + translateTiles(livingRoom[manolitoPosition[1]][manolitoPosition[0]]));
        System.out.println("Nivel de mugre:" + calculateIsDirty(livingRoom));
        System.out.println("===".repeat(livingRoom[0].length));
    }

    public static String translateTiles(int tile) {

        String[] tiles = { " . ", "...", "ooo", "OOO", "000", "(O)", "XXX", "^ ^" };
        return tiles[tile];
    }

    private static int calculateIsDirty(int[][] livingRoom) {

        int dirtyLevel = 0;
        for (int ejeY = 0; ejeY < livingRoom.length; ejeY++) {
            for (int ejeX = 0; ejeX < livingRoom.length; ejeX++) {
                dirtyLevel = dirtyLevel + livingRoom[ejeX][ejeY];
            }

        }

        return dirtyLevel;
    }

    static void cleanScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
