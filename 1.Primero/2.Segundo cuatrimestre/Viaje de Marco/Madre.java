class Madre {
    private double speed;
    private double hours;

    private final double MAX_SPEED = 9.0;
    private final double MIN_SPEED = 6.0;
    private final double MAX_HOURS = 9.0;
    private final double MIN_HOURS = 6.0;

    private final double SLOWED_CAUSE_HEAVY_RAIN = 0.25;
    private final double SLOWED_CAUSE_NORMAL_RAIN = 0.50;

    public void update(Weather weather) {
        double speedMultiplier = 1.0;

        if (weather.isRainingHard()) {
            speedMultiplier = SLOWED_CAUSE_HEAVY_RAIN;
        } else if (weather.isRaining()) {
            speedMultiplier = SLOWED_CAUSE_NORMAL_RAIN;
        }

        this.hours = Math.random() * (MAX_HOURS - MIN_HOURS) + MIN_HOURS;
        this.speed = (Math.random() * (MAX_SPEED - MIN_SPEED) + MIN_SPEED) * speedMultiplier;
    }

    public double moves() {
        return speed * hours;
    }
    
    public double getSpeed() { return speed; }
    public double getHours() { return hours; }
}