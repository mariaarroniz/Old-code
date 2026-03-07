class Game {

    public static void main(String[] args) {
        
        Game game = new Game();
        game.start();

    }

    private void start(){

        World world = new World();
        world.contaminate();
        boolean surfaceDirty = true;
        
        Vacuum manolito = new Vacuum("Manolito");
        manolito.spawn(world);

        while (surfaceDirty){
            manolito.moves(vacuumCoordinates, world);
            world.cleans(world, vacuumCoordinates);
            world.prints(world, vacuumCoordinates);
            surfaceDirty = isDirty(world);
            pause(0.5);


        }


    }

    static void pause(double seconds) {
        try {
            Thread.sleep((int) (1000 * seconds));
        } catch (InterruptedException e) {
        }
    }
}


