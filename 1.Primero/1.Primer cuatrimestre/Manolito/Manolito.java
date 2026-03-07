class Manolito {

    
    public static void main(String[] args) {

        int[][] livingRoom = {
                { 6, 4, 4, 0, 2, 2, 0, 0, 0, 0, 1, 0, 0 },
                { 0, 3, 2, 0, 0, 3, 0, 4, 0, 0, 2, 0, 1 },
                { 1, 1, 1, 0, 3, 0, 2, 0, 0, 0, 3, 2, 0 },
                { 2, 0, 2, 0, 0, 3, 3, 3, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 1, 0, 0 },
                { 0, 0, 4, 4, 0, 0, 0, 0, 0, 0, 1, 0, 0 },
                { 0, 1, 2, 0, 4, 2, 2, 1, 3, 0, 0, 0, 0 },
                { 1, 0, 2, 3, 4, 0, 2, 3, 0, 2, 2, 0, 0 },
                { 0, 0, 0, 1, 1, 0, 0, 3, 1, 0, 1, 0, 1 },
                { 2, 0, 1, 1, 0, 0, 3, 3, 0, 0, 0, 2, 3 },
                { 0, 0, 3, 0, 1, 1, 2, 3, 0, 0, 0, 0, 0 },

        };

        int manolitoX = 0;
        int manolitoY = 0;

        for (int i=1;i<=20;i++){
            if (Math.random()<0.7) manolitoY = manolitoY + (Math.random()<0.5?1:-1);
            if (Math.random()<0.2) manolitoX = manolitoX + (Math.random()<0.5?1:-1);
            
            printLivingRoom(livingRoom, manolitoX,manolitoY);
        }


    }

    private static void printLivingRoom(int[][] livingRoom, int manolitoX, int manolitoY) {
        
        final int MANOLITO = 5;
        
        cleanScreen();
        
        for (int row = 0; row < livingRoom.length; row++) {
            for (int column = 0; column < livingRoom[row].length; column++) {
                
                System.out.print(translate(livingRoom[row][column]));
                
                if (row == manolitoX && column == manolitoY){
                    System.out.print(translate(livingRoom[][]));

                } else {

                }
            }
            System.out.println();
        }
    }

    private static String translate (int i){
        String [] elements = {" . ", "...", "ooo", "OOO", "***", "(O)"};
        return elements [i];
    }

    static void cleanScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}