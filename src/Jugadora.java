import java.util.Date;

public class Jugadora {
    // Atributos
    private String nick;
    private Date fechaNacimiento;
    private Videojuego[] arrayJuegos;
    private int cantidadJuegos;

    // Constructor
    public Jugadora(String pNick, Date pNacimiento){
        // Podemos suponer que a la hora de crear una jugadora no tiene juegos
        this.nick = pNick;
        this.fechaNacimiento = pNacimiento;
        this.arrayJuegos = new Videojuego[1500];
        this.cantidadJuegos = 0;
    }

    // Getter y setter
    public String getNick(){
        return this.nick;
    }

    public void setNick(String pN){
        this.nick = pN;
    }

    // Otros métodos

    // Comprueba si esa jugadora tiene el juego con el título que le hemos pasado. En caso de tenerlo devuelve true, si no devuelve false.
    public boolean existeJuego(String titulo){
        // Vamos a recorrer el array de los videojuegos buscando si existe ese juego
        // Si existe devuelve true si no devuelve false

        // Para recorrer vamos a usar un for que irá desde 0 hasta cantidadJuegos - 1
        for(int i = 0; i < this.cantidadJuegos; i++){
            Videojuego v = this.arrayJuegos[i]; // Conseguimos el videojuego actual
            // Comprobamos que coincidan el título con el getNombre
            if(v.getNombre() == titulo){
                return true;
            }
        }

        // Si ha acabado de recorrer el array y no devuelve true significa que no lo ha encontrado
        // Tenemos que devolver false
        return false;
    }

    // Añade un videojuego al array de videojuegos. Cuidado, puede que ese videojuego ya lo tenga en su biblioteca (array), así que si lo tiene no tenemos que añadirlo. 
    public void addJuego(Videojuego v){
        // Lo primero es comprobar si puede añadir juegos (si tiene menos de 1500) y si el juego existe ya en su array o no
        // Para ello vamos a basarnos en el método ya cread existeJuego
        if(this.cantidadJuegos < 1500 && !this.existeJuego(v.getNombre())){
            this.arrayJuegos[this.cantidadJuegos] = v;
            this.cantidadJuegos++;
        }
    }

    // Devuelve la cantidad de videojuegos pasados que tiene esa persona. 
    public int cuantosPasados(){
        // Vamos a recorrer el array y comprobar si tiene el boolean de pasado a true
        // Cada vez que encontremos uno le sumamos uno al contador y al final lo devolvemos
        int pasados = 0;
        for(int i = 0; i < this.cantidadJuegos; i++){
            Videojuego v = this.arrayJuegos[i];
            if(v.getPasado()){
                pasados++;
            }
        }

        return pasados;
    }

    // Devuelve el NOMBRE del videojuego que más horas tiene jugadas la jugadora.
    public String tiempoJugadoMas(){
        // Recorremos el array buscando el que más tenga 
        String respuesta = "";
        int tiempoMax = 0;
        for(int i = 0; i < this.cantidadJuegos; i++){
            Videojuego v = this.arrayJuegos[i];
            if(tiempoMax < v.getTiempoJugado()){ // Comparamos el tiempo del juego actual con el máximo
                respuesta = v.getNombre(); // Actualizamos valores
                tiempoMax = v.getTiempoJugado();
            }
        }
        return respuesta;
    }

    // Printea en pantalla el nombre y el tiempo jugado de todos los videojuegos de la jugadora
    public void printearJuegos(){
        // Recorremos el array 
        for(int i = 0; i < this.cantidadJuegos; i++){
            Videojuego v = this.arrayJuegos[i]; // Cogemos la instancia
            // Printeamos los valores correspondientes
            System.out.println(v.getNombre() + " ha jugado " + v.getTiempoJugado() + " minutos");
        }
    }

    public int cuantosPlatinos(){
        int acum = 0;
        for(int i = 0 ; i < this.cantidadJuegos; i++){
            if (this.arrayJuegos[i].tienePlatino()){
                acum++;
            }
        } 

        return acum;
    }

    public int cuantosPuntos(){
        int acum = 0;
        for(int i = 0 ; i < this.cantidadJuegos; i++){
            acum += this.arrayJuegos[i].sumarPuntos();
        } 

        return acum;
    }

}
