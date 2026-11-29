package ud05Medieval;

public class MedievalMain {

    // Recorre el array de personajes y llama a los métodos comunes sin comprobar subclases
    public static void ejecutarTurnoGeneral(Personaje[] aPersonajes, int danio) {
        int i;

        for (i = 0; i < aPersonajes.length; i++) {
            if (aPersonajes[i] != null) {
                aPersonajes[i].presentarse();
                aPersonajes[i].play();
                aPersonajes[i].recibirDanio(danio);
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {
        Campesino campesino;
        Mago mago;
        Soldado soldado;
        Personaje[] aPersonajes;

        campesino = new Campesino("Tomás", 2, 60, "Azada", 4);
        mago = new Mago("Merlín", 8, 75, 10, Mago.TipoAtaque.FUEGO);
        soldado = new Soldado("Arturo", 6, 110, "Espada larga", 8);

        // Prueba individual
        campesino.presentarse();
        campesino.play();
        campesino.venderCosecha();
        campesino.recibirDanio(20);
        System.out.println();

        mago.presentarse();
        mago.play();
        mago.meditar(5);
        mago.recibirDanio(20);
        System.out.println();

        soldado.presentarse();
        soldado.play();
        soldado.recibirDanio(20);
        System.out.println("====================================");

        // Array polimórfico único (en lugar de ArrayList)
        aPersonajes = new Personaje[3];
        aPersonajes[0] = campesino;
        aPersonajes[1] = mago;
        aPersonajes[2] = soldado;

        ejecutarTurnoGeneral(aPersonajes, 20);
    }
}
