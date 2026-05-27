import java.util.Date;

public class Main {
    public static void main(String[] args) throws Exception {

        // Creamos unos trofeos
        Trofeo t1 = new Trofeo("Trofeo 1", "Desc 1", "Bronce", false);
        Trofeo t2 = new Trofeo("Trofeo 1", "Desc 1", "Bronce", false);
        Trofeo t3 = new Trofeo("Trofeo 1", "Desc 1", "Bronce", false);
        Trofeo t4 = new Trofeo("Trofeo 1", "Desc 1", "Bronce", false);
        Trofeo t5 = new Trofeo("Trofeo 1", "Desc 1", "Bronce", false);
        Trofeo t6 = new Trofeo("Trofeo 1", "Desc 1", "Bronce", false);

        // Creamos un par de videojuegos
        Videojuego v1 = new Videojuego("Super Mario 64", 1998, false, 125, 9.5);
        Videojuego v2 = new Videojuego("Dark Souls III", 2016, true, 1140, 8.2);
        Videojuego v3 = new Videojuego("Persona 5 Royal", 2018, true, 11526, 10.0);
        Videojuego v4 = new Videojuego("TLOZ: Ocarina of time", 1998, false, 95, 9.8);
        Videojuego v5 = new Videojuego("Uncharted 3", 2013, true, 4596, 7.2);

        // Creamos una jugadora
        Date d = new Date();
        Jugadora j = new Jugadora("JonAnderAsua", d);

        j.addJuego(v1);
        j.addJuego(v2);
        j.addJuego(v3);
        j.addJuego(v4);
        j.addJuego(v5);

        if(j.existeJuego("Uncharted 3")){
            System.out.println("El videojuego Uncharted 3 está en la biblioteca"); // Tiene que printear esto
        } else {
            System.out.println("El videojuego Uncharted 3 NO está en la biblioteca");
        }

        if(j.existeJuego("Uncherted 2")){
            System.out.println("El videojuego Uncharted 2 está en la biblioteca"); 
        } else {
            System.out.println("El videojuego Uncharted 2 NO está en la biblioteca"); // Tiene que printear esto
        }

        Videojuego v6 = new Videojuego("Clair Obscure: Expedition 33", 2025, true, 5648, 8.1);
        j.addJuego(v6);

        System.out.println("El jugador " + j.getNick() + " tiene" + j.cuantosPasados() + " juegos pasados");

        System.out.println("El juego que más ha jugado el jugador " + j.getNick() + " ha sido: " + j.tiempoJugadoMas());

        j.printearJuegos();
    }
}
