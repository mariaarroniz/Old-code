class Amedio {

    private boolean isTired;
    private boolean escapes;

    private final double CHANCES_OF_AMEDIO_TIRED = 0.25;
    private final double CHANCES_OF_AMEDIO_SCAPES = 0.15;

    public void update() {

        double chancesOfAmedioScapes = Math.random();
        double chancesOfAmedioTired = Math.random();

        resetAmedio();

        if (chancesOfAmedioTired <= CHANCES_OF_AMEDIO_TIRED) {
            isTired = true;
        }
        if (chancesOfAmedioScapes <= CHANCES_OF_AMEDIO_SCAPES) {
            escapes = true;
        }

    }

    public void resetAmedio() {
        isTired = false;
        escapes = false;
    }

    public boolean isTired() {
        return isTired;
    }

    public boolean escapes() {
        return escapes;
    }

}
