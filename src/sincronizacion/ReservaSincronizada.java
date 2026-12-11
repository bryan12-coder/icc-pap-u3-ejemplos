package sincronizacion;

public class ReservaSincronizada extends Reserva{
    public ReservaSincronizada(int disponibilidad){
        super(disponibilidad);
    }
    @Override
    public synchronized boolean reservar() {
       //El hilo adquiere automaticamente el monitoer this
       //Ningun otro puede adquirirlo mientras el primero lo usa 
       //es decir mientras este metodo este en ejecucion
       //se logra adicionando sincroniyzed al metodo
        return super.reservar();
    }
    
}
