class Library {

    public Library(double open, double close, Book books) {
    }

    
    
}

class User {

    private Stirng name;
    private int cardNumber;

    public User(String name, int cardNumber) {
        this.name = name;
        this.cardNumber = cardNumber;
    }

    public void changeName(String name) {
    }

    public void changeCardNumber(int cardNumber) {

    }

    public String show() {
        return this.name + "[" + this.cardNumber + "]";
    }

    public static void main(String[] args) {

        User maria = new User("Maria", 69);
        System.out.println(maria.show);

        User alberto = new User("Alberto", 420);
        System.out.println(alberto.show);

    }
}

class Book {

    private Stirng name;
    private int number;

    public Book(String name, int number) {
        this.name = name;
        this.number = number;
    }

    public String scan() {
        return this.number + "[" + this.name + "]";
    }

    public static void main(String[] args) {
        
        Book bienvenidosADreamland = new Book("Bienvenidos a Dreamland", 1);
        Book ascendidos = new Book("Ascendidos", 2);

    }

}
