import java.util.Scanner;

class ViajeDeMarco2 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		String inputUsusario;

		int day = 0;
		boolean lookingForMom = true;
		double distanceMarcoMom = 350;

		final double CHANCES_OF_HEAVY_RAIN = 0.1;
		final double SLOWED_CAUSE_HEAVY_RAIN = 0.25;
		final double CHANCES_OF_NORMAL_RAIN = 0.4;
		final double SLOWED_CAUSE_NORMAL_RAIN = 0.75;
		final double CHANCES_OF_AMEDIO_TIRED = 0.25;
		final double SLOWED_CAUSE_AMEDIO_TIRED = 0.9;
		final double CHANCES_OF_AMEDIO_SCAPED = 0.15;
		final double HOURS_LOST_CAUSE_AMEDIO = 2.0;
		final double MOM_SLOWED_CAUSE_NORMAL_RAIN = 0.5;
		final double CHANCES_OF_MARCO_RUNNING = 0.5;
		final double DISTANCE_MARCO_MOM_TO_RUN = 50.0;
		final double MARCO_RUNS = 25.0;
		final String LINE_BETWEEN_DAYS = "-".repeat(90);
		final String FINAL_LINE = "*".repeat(49);

		System.out.print("""
				DIARIO DEL VIAJE DE MARCO
				=========================
				""");
		do {
			day++;
			System.out.println("DÍA " + day);

			double marcoHours = Math.random() * (10 - 8) + 8;
			double marcoSpeed = Math.random() * (15 - 10) + 10;

			double chancesOfRainMarco = Math.random();
			if (chancesOfRainMarco <= CHANCES_OF_HEAVY_RAIN) {
				marcoSpeed = marcoSpeed * SLOWED_CAUSE_HEAVY_RAIN;
				System.out.println("¡Ha llovido muchísimo!");
			} else if (chancesOfRainMarco <= CHANCES_OF_NORMAL_RAIN) {
				marcoSpeed = marcoSpeed * SLOWED_CAUSE_NORMAL_RAIN;
				System.out.println("Ha llovido un poco");
			} else {
				System.out.println("Ha hecho un buen día");

			}

			double chancesOfAmedioTired = Math.random();
			if (chancesOfAmedioTired <= CHANCES_OF_AMEDIO_TIRED) {
				marcoSpeed = marcoSpeed * SLOWED_CAUSE_AMEDIO_TIRED;
				System.out.println("Amedio se cansó y tuve que cargarle");
			}
			double chancesOfAmedioScaped = Math.random();
			if (chancesOfAmedioScaped <= CHANCES_OF_AMEDIO_SCAPED) {
				marcoHours = marcoHours - HOURS_LOST_CAUSE_AMEDIO;
				System.out.println("¡He perdido tiempo buscando a Amedio!");
			}

			double marcoMoves = marcoSpeed * marcoHours;

			System.out.println(
					"Avancé " + marcoHours + " horas a " + marcoSpeed + " Km/h recorriendo " + marcoMoves + " Km");

			double momHours = Math.random() * (9 - 6) + 6;
			double momSpeed = Math.random() * (9 - 6) + 6;

			double ChancesOfRainMom = Math.random();
			if (ChancesOfRainMom <= CHANCES_OF_HEAVY_RAIN) {
				momSpeed = momSpeed * SLOWED_CAUSE_HEAVY_RAIN;
				System.out.println("¡A mamá le ha llovido muchísimo!");
			} else if (ChancesOfRainMom <= CHANCES_OF_NORMAL_RAIN) {
				momSpeed = momSpeed * MOM_SLOWED_CAUSE_NORMAL_RAIN;
				System.out.println("A mamá le ha llovido un poco");
			} else {
				System.out.println("A mamá le ha hecho un buen día");
			}

			double momMoves = momSpeed * momHours;

			System.out.println(
					"Mamá pudo avanzar " + momHours + " horas a " + momSpeed + " Kn/h recorriendo " + momMoves + " Km");

			distanceMarcoMom = distanceMarcoMom - marcoMoves + momMoves;

			double chancesOfMarcoRunning = Math.random();
			if (chancesOfMarcoRunning <= CHANCES_OF_MARCO_RUNNING && distanceMarcoMom <= DISTANCE_MARCO_MOM_TO_RUN) {
				distanceMarcoMom = distanceMarcoMom - MARCO_RUNS;
				System.out.println("A Marco le dicen que han visto a su mamá, y rompe a correr!!!");
			}

			if (distanceMarcoMom <= 0) {
				lookingForMom = !lookingForMom;
				System.out.println(FINAL_LINE + "\n" + "Al final del día " + day + " Marco encuentra a su madre!!!"
						+ "\n" + FINAL_LINE);
			} else {
				System.out.println("Al final del día " + day + " la distancia entre Marco y su madre es de "
						+ distanceMarcoMom + " Km");
				System.out.println(LINE_BETWEEN_DAYS);
			}
			
			

			inputUsusario = scanner.nextLine();

		} while (lookingForMom);
		
		
	}
}