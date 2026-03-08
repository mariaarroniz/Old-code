import java.time.LocalTime;

class Library {
    LocalTime open;
    LocalTime close;
    Book books;

    public Library(LocalTime open, LocalTime close, Book books) {
        this.open = open;
        this.close = close;
        this.books = books;
    }

    public static void main(String[] args) {
        Library library = new Library(LocalTime.of(9, 0), LocalTime.of(17, 0), null);
        
        User maria = new User("Maria", 4);
        maria.print();
        
        Book bienvenidosADreamland = new Book("Bienvenidos a Dreamland", 1);
        bienvenidosADreamland.print();
        Book ascendidos = new Book("Ascendidos", 2);
        ascendidos.print();
    }
}

class User {
    private String name;
    private int cardNumber;

    public User(String name, int cardNumber) {
        this.name = name;
        this.cardNumber = cardNumber;
    }

    public void changeName(String name) {
        this.name = name;
    }

    public void changeCardNumber(int cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void print() {
        System.out.println(this.name + "[" + this.cardNumber + "]");
    }
}

class Book {

    private String name;
    private int number;

    public Book(String name, int number) {
        this.name = name;
        this.number = number;
    }

    public void print() {
        System.out.println(this.name + "[" + this.number + "]");
    }
}
