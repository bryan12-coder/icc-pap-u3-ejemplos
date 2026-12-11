package sincronizacion;

public class HiloReserva extends Thread{
    private final Reserva reserva;

    //Dependencia del recurso comportido
    public HiloReserva(String nombre, Reserva reserva){
        super(nombre);
        this.reserva=reserva;


    }
    @Override
    public void run() {
        //  Todos los hilos utilizaran el mismo recursos compartido
        boolean resultado=reserva.reservar();
        System.out.println(getName() + " -> Resultado" + (resultado ? "completado": "Sin completar"));
    }
    
}
