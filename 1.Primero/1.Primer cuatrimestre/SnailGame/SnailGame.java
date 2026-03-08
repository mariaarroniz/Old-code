import java.util.Scanner;

class SnailGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String inputUsuario;

        double snailDepth = (int) (Math.random() * 10) + 10;

        int day = 0;

        boolean snailInside = true;
        boolean snailAlive = true;

        double maxRise = 4.0;
        final double MIN_RISE = 1.0;

        double maxFall = 2.0;
        final double MIN_FALL = 0.0;

        while (snailAlive && snailInside) {
            day++;
            System.out.print("Día: [" + day + "] / ");

            if (day == 1) {
                System.out.print("Cayó hasta: [" + snailDepth + "] / ");
            }

            if (day > 20) {
                maxRise = 2.0;
            } else if (day > 10) {
                maxRise = 3.0;
            }

            double snailRises = Math.random() * (maxRise - MIN_RISE) + MIN_RISE;
            System.out.print("Sube: [" + snailRises + "] / ");
            snailDepth = snailDepth - snailRises;

            if (snailDepth < 0) {
                snailInside = false;
            } else {
                double snailFalls = Math.random() * (maxFall - MIN_FALL) + MIN_FALL;
                System.out.print("Baja: [" + snailFalls + "] / ");
                snailDepth = snailDepth + snailFalls;
                System.out.print("Altura al final del día: [" + snailDepth + "]");

                double chancesOfCar = Math.random();
                if (chancesOfCar <= 0.35) {
                    System.out.println("Pasa un coche!");
                    snailDepth = snailDepth + 2;
                    System.out.println("Presiona Enter para continuar tras el susto...");
                    scanner.nextLine();
                }
            }

            if (day == 50) {
                snailAlive = false;
            }
        }
    }
}