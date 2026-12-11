public class ContadorCompartido {
    private int value;
    public ContadorCompartido(){
        value=0;

    }
    public synchronized void incrementar(){
        value++;
    }
    public synchronized int getValeu(){
        return value;
    }
    
}
