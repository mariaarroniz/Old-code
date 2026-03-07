class Subject {

    private String name;
    private String id;
    private int credits;
    
    public Subject(String name, String id, int credits){
        this.name=name;
        this.id=id;
        this.credits=credits;
    }
    public Subject(String name){
        this(name, name.subtring(0,4).toUpperCase(),0);
    }
    public Subject(Subject subject){
        this(subject.name, subject.id, subject.credits);
    }
    
    public String show(){
        return this.name + "[" + this.credits+"]";
    }

    public String showId(){
        return this.id;
    }
   
    public void changeName(String name){
    }

    public void changeCredits(int credits){
    }
    
    public static void main(String[] args){

        Subject programacion = new Subject("Programación 2", "PRG2", 6);
        System.out.println(programacion.show);

        Subject matematicas= new Subject("Matematicas 2", "MAT2", 6);
        System.out.println(matematicas.show);

        Subject logica = new Subject("Logica", "LOG1", 6);
    }
}

class Schedule{
    
    private Subject[][] subjects;
    
    public Schedule(){
        subjects = new Subjects[5][8];
    }

    public void addSubject(Subject subject, int day, int hour){
        this.subjects[day][hour]=subject;
    }

    public void exchange(int firstDay, int firstHour, int secondDay, int secondHour){

    }
     
    public String show(){
        String schedule ="";
        for(int hour=0;hour<8;hour++){
            for(int day=0;day<5;day++){
                if(subjects[day][hour]!=null){
                    schedule = schedule + subjects[day][hour].showId() + " ";
                }else{
                    schedule=schedule+"----";
                }

            }
            schedule = schedule + "\n";
        }
        return schedule;
    }

    public static void main(String[] args) {
        schedule horario = new Schedule();
        
        Subject unaAsignatura = new Subject ("Matematicas 2");
        horario.addSubject(unaAsignatura, 1, 1);
        
        System.out.println(horario.show);
    }


}
