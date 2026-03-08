class Marco {

    private double speed;
    private double hours;

    private final double MAX_SPEED_PER_DAY = 15.0;
    private final double MIN_SPEED_PER_DAY = 10.0;
    private final double MAX_HOURS_PER_DAY = 10.0;
    private final double MIN_HOURS_PER_DAY = 8.0;

    final double SLOWED_CAUSE_HEAVY_RAIN = 0.25;
    final double SLOWED_CAUSE_NORMAL_RAIN = 0.75;
    final double SLOWED_CAUSE_AMEDIOS_TIRED = 0.9;
    final double HOURS_LOST_CAUSE_AMEDIO = 2.0;

    public void update(Weather weather, Amedio amedio) {

        double speddMultiplier = 1.0;
        double hoursDelay = 0.0;

        if (weather.isRainingHard()) {
            speddMultiplier = SLOWED_CAUSE_HEAVY_RAIN;
        } else if (weather.isRaining()) {
            speddMultiplier = SLOWED_CAUSE_NORMAL_RAIN;
        }


        if (amedio.isTired()) {
            speddMultiplier *= SLOWED_CAUSE_AMEDIOS_TIRED;
        }

        if (amedio.escapes()) {
            hoursDelay = HOURS_LOST_CAUSE_AMEDIO;
        }

        this.speed = (Math.random() * (MAX_SPEED_PER_DAY - MIN_SPEED_PER_DAY) + MIN_SPEED_PER_DAY) * speddMultiplier;
        this.hours = (Math.random() * (MAX_HOURS_PER_DAY - MIN_HOURS_PER_DAY) + MIN_HOURS_PER_DAY) - hoursDelay;

    }

    public double moves() {
        return speed * hours;
    }

}
