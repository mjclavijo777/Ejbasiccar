public class Carro {

    private boolean encendido = false;

    public Carro() {
    }

    public void encender() {
        if (!encendido) {
            encendido = true;
            System.out.println("El carro ha sido encendido.");
        } else {
            System.out.println("El carro ya estaba encendido.");
        }
    }

    public void apagar() {
        if (encendido) {
            encendido = false;
            System.out.println("El carro ha sido apagado.");
        } else {
            System.out.println("El carro ya estaba apagado.");
        }
    }

    public boolean estaEncendido() {
        return encendido;
    }

    public void marchaAdelante() {
        if (!encendido) {
            System.out.println("No puedes avanzar. El carro está apagado.");
            return;
        }

        System.out.println("Avanzando...");
        System.out.println("Girando a la derecha " + girarDer() + " grados.");
    }

    public void marchaAtras() {
        if (!encendido) {
            System.out.println("No puedes retroceder. El carro está apagado.");
            return;
        }
		
		System.out.println("Reversa...");
		System.out.println("Girando a la derecha " + girarIzq() + " grados.");
        System.out.println("Frenando...");
    }

    private void frenar() {
        System.out.println("Frenando...");
    }

    private int girarDer() {
        return 90;
    }

    private int girarIzq() {
        return 90;
    }
}
