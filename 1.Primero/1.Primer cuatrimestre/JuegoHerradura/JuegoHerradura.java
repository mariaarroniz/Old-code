import java.util.Scanner;

class JuegoHerradura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean nanehPlaying = true;
        boolean armandPlaying = true;
        int nanehPoints = 0;
        int armandPoints = 0;
        final int POINTS_TO_WIN = 50;
        final double CHANCES_NANEH_STARTS = 0.5;
        final double CHANCES_FIRST_SECTION = 0.1;
        final double CHANCES_SECOND_SECTION = 0.22;
        final int FIRST_SECTION=1.0;
        final int SECOND_SECTION=2.0;
        final int THIRD_SECTION=3.0;


        while (nanehPlaying && armandPlaying) {

            double whoStarts = math.random();
            if (whoStarts<CHANCES_NANEH_STARTS){
                String nanehStarts = "empieza Naneh";
            }else {
                String armandStarts = "empieza Armand";
            }

            double nanehThrow=Math.random();
            if (nanehThrow<=CHANCES_FIRST_SECTION){
                nanehThrow=FIRST_SECTION;
                String nanehFirstSection = "Naneh: [Tramo 1]";
            }else if (nanehThrow<=CHANCES_SECOND_SECTION){
                nanehThrow=SECOND_SECTION;
                String naneSecondSection = "Naneh: [Tramo 2]";
            }else {
                nanehThrow=THIRD_SECTION;
                String nanehThirdSection = "Naneh: [Tramo 3]";
            }

            double armandThrow=Math.random();
            if (armandThrow<=CHANCES_FIRST_SECTION){
                armandThrow=FIRST_SECTION;
                String armandFirtsSection = "Armand: [Tramo 1]";
            }else if(armandThrow<=CHANCES_SECOND_SECTION){
                armandThrow=SECOND_SECTION;
                String armandSecondSection = "Armand: [Tramo 2]";
            }else{
                armandThrow=THIRD_SECTION;
                String armandThirdSection = "Armand: [Tramo 3]";
            }

            calculatePoints(nanehPoints, armandPoints);

            printStatistics();

            if (nanehPoints >= POINTS_TO_WIN) {
                nanehPlaying = !nanehPlaying;
            }
            if (armandPoints >= POINTS_TO_WIN) {
                armandPlaying = !armandPlaying;
            }
            inputUsuario = scanner.nextLine();
        }

    }
    public static void calculatePoints(int nannehPoints, int armandPoints){
        if (nanehThrow==armandThrow){
            nannehPoints= nannehPoints+1;
            armandPoints=armandPoints+1;
        }
        if (nanehThrow){}
    }
    public static void printStatistics(){}
}