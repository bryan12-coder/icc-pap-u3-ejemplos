package sincronizacion;

public class ReservaMonitor extends Reserva {
    // Objeto privado utilizado para monitoreo
    private final Object monitor;

    public ReservaMonitor(int disponibles) {
        super(disponibles);
        monitor = new Object();
    }

    @Override
    public boolean reservar() {
        String nombre = Thread.currentThread().getName();
        // Esta linea de codigo no necesita exclusion mutua

        System.out.println(nombre + " -> solicita una reserva");

        // El hilo uno que se llama juan, va a intentar adquirir el monitor(obj)
        synchronized (monitor) {
            // INICIO DE LA SECCION CRITICA
            if (disponibles > 0) {
                System.out.println(nombre + " -> encuentra " + disponibles + "plazas");

                // Tiempo de simulacion de espera de la reserva
                simularProceso();
                disponibles--;
                System.out.println(nombre + " -> realizo reserva");
                return true;

            }
            //Fin de la seccion criticaq
             System.out.println(nombre + " -> no encontro plazas");
            return false;

        }
    }
    @Override
    public int getDisponibles() {
        synchronized(monitor){
            return disponibles;
        }
    }

}
