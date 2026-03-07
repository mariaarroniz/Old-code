import java.util.Scanner;

class GuacamoleMexicano{

    public static void main(String[] args){
        
        Scanner scanner = new Scanner(System.in);

        int turnos = 0;
        final int TURNOS_MAXIMOS = 15;
    

        for (turnos=0; turnos<=TURNOS_MAXIMOS; turnos++ ) {
        System.out.println("Turno " + turnos);
        System.out.println("Elige qué casilla quieres golpear");
        int casilla = scanner.nextInt();
        int casillaOcupada = (int) Math.random() * (16-1) + 1;
        


        if (casilla == casillaOcupada){
        System.out.println("Has acertado!!");

        } else { System.out.println("Fallaste, el topo estaba en " + casillaOcupada);}
        }
     
    
    
    
    }
}