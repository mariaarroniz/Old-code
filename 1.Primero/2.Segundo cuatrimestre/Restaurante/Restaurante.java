class Simulacion{
    public static void main(String[] args) {
        Restaurante restaurante = new Restaurante ("Britannia", 2, false);
        restaurante.abrirRestaurante();

        Cliente cliente1 = new Cliente("María");
        Reserva miReserva = new Reserva (cliente1);

        Cliente cliente2 = new Cliente("Alberto");
        Reserva suReserva = new Reserva(cliente2);
        
        Mesa mesa1 = new Mesa (1, false);
        Mesa mesa2 = new Mesa (2, false);

        if(!mesa1.isOcupada()){
            mesa1.recibirCliente(cliente1);
        }

        if(mesa1.isOcupada()&& !mesa2.isOcupada()){
            mesa2.recibirCliente(cliente2);
        }

        restaurante.cerrarRestaurante();
    }
}
class Restaurante {
    private String nombre;
    private int mesas;
    private boolean abierto;

    public Restaurante(String nombre, int mesas, boolean abierto){
        this.nombre = nombre;
        this.mesas = mesas;
        this.abierto = abierto;
    }

    public void abrirRestaurante(){
        this.abierto = true;
    }

    public void cerrarRestaurante(){
        this.abierto = false;
    }


    public boolean liberarMesa(Mesa numeroMesa){
        numeroMesa.setOcupada(false);
        return true;
    }
}

class Cliente {
    private String nombre;

    public Cliente(String nombre){
        this.nombre = nombre;
    }
}

class Reserva {
    private Cliente cliente;
   
    public Reserva(Cliente cliente){
        this.cliente = cliente;
    }
}

class Mesa {
    private int numeroMesa;
    private boolean ocupada;

    public Mesa (int numeroMesa,boolean ocupada){
        this.numeroMesa = numeroMesa;
        this.ocupada = ocupada;
    }

    public void recibirCliente(Cliente cliente){
        this.ocupada = true;
    }

    public boolean isOcupada(){
        return this.ocupada;
    }
    public void setOcupada(boolean ocupada){
        this.ocupada = ocupada;
    }
}
