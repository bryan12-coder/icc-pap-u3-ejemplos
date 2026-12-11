public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Inicio: " + Thread.currentThread().getName());
        //runEjemplo1();
        //runEjemplo2();
        //runEjemplo3();
        runEjemplo4();
    }

    private static void runEjemplo4() throws InterruptedException {
        System.out.println("Ejmeplo 4");
        Thread hilo=new HiloEstados("Hilo ejemplo");
         System.out.println("Estado : " + hilo.getState());
         hilo.start();
         System.out.println("Estado : " + hilo.getState());
         Thread.sleep(500);
         System.out.println("Estado : " + hilo.getState());
         
         hilo.join();//Lo que hace es juntar y esperar hasta que se ejecute el otro hilo
         System.out.println("Estado : " + hilo.getState());

    }

    /**
     * crear dos hilos(procesos paralelos) que modifiquen un recurso
     * compartido
     * el Recurso se cre en main hilo principal
     */

    private static void runEjemplo3() {
          System.out.println("Ejmeplo 3");
          ContadorCompartido c= new ContadorCompartido();

          Thread hiloA= new HiloIncrementador("Inc A", c);
          HiloIncrementador hiloB= new HiloIncrementador("Inc B", c);
          hiloA.start();
          hiloB.start();



        
    }

    private static void runEjemplo2() {
        System.out.println("Ejmeplo 2");
        HiloProceso procesoA= new HiloProceso("Proceso A");
          HiloProceso procesob= new HiloProceso("Proceso B");
          procesoA.start();//Concuerrencia
          procesob.run();
          System.out.println("Continua el hilo principal");

       
    }

    private static void runEjemplo1() {
        System.out.println("Ejmeplo 1");
        //INstanciaer Hilo
        HiloProceso proceso= new HiloProceso("Proceso A");
        proceso.start();
        System.out.println("Continua el hilo principal");
        
    }
}
