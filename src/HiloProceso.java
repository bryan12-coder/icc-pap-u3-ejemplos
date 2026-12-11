//Al extender de Thread, puede ser un nuevo proceso(hilo)
//Para ello0 debemos sobreescribir el metodo run()
public class HiloProceso extends Thread{
    private String nombre;

    public HiloProceso(String nombre){
        this.nombre=nombre;
        //super(nombre);

    }
    @Override
    public void run(){
        for(int i=1 ;i<=5;i++){
            System.out.println(nombre + " mensaje:  " + i + " Ejecutando en " + Thread.currentThread().getName());
            try{
                Thread.sleep(2000);

            }catch(InterruptedException e){
                System.err.println(e.getMessage());

            }catch(Exception ex){

            }finally{

            }
            

        }
        
    }


    
}
