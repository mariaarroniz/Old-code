class Weather {

    private boolean rains;
    private boolean rainsHard;

    private final double CHANCES_OF_HEAVY_RAIN = 0.1;
    private final double CHANCES_OF_NORMAL_RAIN = 0.4;

    public void update() {

        double chancesOfRain = Math.random();

        resetRain();

        if (chancesOfRain <= CHANCES_OF_HEAVY_RAIN) {
            rainsHard = true;
        } else if (chancesOfRain <= CHANCES_OF_NORMAL_RAIN) {
            rains = true;
        }

    }

    public void resetRain() {
        rainsHard = false;
        rains = false;
    }

    public boolean isRaining() {
        return rains;
    }

    public boolean isRainingHard() {
        return rainsHard;
    }

}
