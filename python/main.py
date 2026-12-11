import threading
from hilo_proceso import HiloProceso


def main():
    print(f"Inicio: {threading.current_thread().name}")
    # run_Ejemplo_1()
    run_ejemplo_2()


def run_ejemplo_2():
    print("Ejemplo 2")

    hilo_a = HiloProceso("P-A")
    hilo_b = HiloProceso("P-B")

    hilo_a.start()
    hilo_b.run()

    


def run_Ejemplo_1():
    print("Ejemplo 1")

    hilo = HiloProceso("P-A")
    hilo.start()

    print("Continua el hilo principal")


if __name__ == "__main__":
    main()