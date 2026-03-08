import java.util.Scanner;

class Journey {
    private Marco marco = new Marco();
    private Madre madre = new Madre();
    private Amedio amedio = new Amedio();
    private Weather weather = new Weather();
    
    private double distanceMarcoMom = 350.0;
    private int day = 0;
    private boolean lookingForMom = true;

    public void start() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("DIARIO DEL VIAJE DE MARCO\n=========================");

        while (lookingForMom) {
            day++;
            simulateDay();
            scanner.nextLine();
        }
    }

    private void simulateDay() {
        System.out.println("DÍA " + day);
        
        weather.update();
        amedio.update();
        marco.update(weather, amedio);
        madre.update(weather);

        double marcoDistance = marco.moves();
        double madreDistance = madre.moves();

        distanceMarcoMom = distanceMarcoMom - marcoDistance + madreDistance;

        if (distanceMarcoMom <= 50.0 && Math.random() <= 0.5) {
            distanceMarcoMom -= 25.0;
            System.out.println("¡A Marco le dicen que han visto a su mamá y rompe a correr!");
        }

        printReport(marcoDistance, madreDistance);

        if (distanceMarcoMom <= 0) {
            lookingForMom = false;
            System.out.println("*************************************************");
            System.out.println("¡Al final del día " + day + " Marco encuentra a su madre!");
            System.out.println("*************************************************");
        }
    }

    private void printReport(double marcoDist, double madreDist) {
        if (weather.isRainingHard()) System.out.println("¡Ha llovido muchísimo!");
        else if (weather.isRaining()) System.out.println("Ha llovido un poco");
        
        if (amedio.isTired()) System.out.println("Amedio se cansó y tuve que cargarle");
        if (amedio.escapes()) System.out.println("¡He perdido tiempo buscando a Amedio!");

        System.out.printf("Marco recorrió %.2f Km. Mamá avanzó %.2f Km.%n", marcoDist, madreDist);
        if (distanceMarcoMom > 0) {
            System.out.printf("Distancia restante: %.2f Km%n", distanceMarcoMom);
            System.out.println("-".repeat(50));
        }
    }
}