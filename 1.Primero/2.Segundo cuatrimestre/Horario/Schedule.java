public class Schedule {

    private Assignment[][] assignments;

    public Schedule() {
        assignments = new Assignment[5][3];
    }

    public void addAssignment(Assignment assignment, int day, int hour) {
        this.assignments[day][hour] = assignment;
    }

    public void exchange(int firstDay, int firstHour, int secondDay, int secondHour) {
        Assignment termporalAssignment = assignments[firstDay][firstHour];
        assignments[firstDay][firstHour] = assignments[secondDay][secondHour];
        assignments[secondDay][secondHour] = termporalAssignment;
    }

    public String show() {
        String schedule = "";
        for (int hour = 0; hour < 8; hour++) {
            for (int day = 0; day < 5; day++) {
                if (assignments[day][hour] != null) {
                    schedule = schedule + assignments[day][hour].showId() + " ";
                } else {
                    schedule = schedule + "----";
                }

            }
            schedule = schedule + "\n";
        }
        return schedule;
    }

    public static void main(String[] args) {

        Schedule schedule = new Schedule();

        Assignment tic = new Assignment("TIC", 13, 6);
        schedule.addAssignment(tic, 1, 1);
        schedule.addAssignment(tic, 4, 3);

        Assignment mate = new Assignment("Matematicas II", 14, 6);
        schedule.addAssignment(mate, 1, 2);
        schedule.addAssignment(mate, 4, 1);

        Assignment discreta = new Assignment("M.Discreta", 02, 6);
        schedule.addAssignment(discreta, 2, 1);
        schedule.addAssignment(discreta, 3, 1);

        Assignment progra = new Assignment("Programacion II", 26, 6);
        schedule.addAssignment(progra, 2, 3);
        schedule.addAssignment(progra, 5, 2);

        Assignment logica = new Assignment("Logica", 12, 6);
        schedule.addAssignment(logica, 4, 2);
        schedule.addAssignment(logica, 5, 3);

        System.out.println(schedule.show());

    }

}
