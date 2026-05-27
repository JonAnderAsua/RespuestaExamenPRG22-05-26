public class Videojuego{
    // Atributos
    private String nombre;
    private int yearLanzamiento;
    private boolean pasado;
    private int tiempoJugado;
    private double nota; // Si evaluamos que pueden ser notas sin coma podría valer un tipo int
    private Trofeo[] aTrofeos;
    private int iTrofeos;

    // Constructor
    public Videojuego(String pNombre, int pYear, boolean pPasado, int pTiempo, double pNota){
        this.nombre = pNombre;
        this.yearLanzamiento = pYear;
        this.pasado = pPasado;
        this.tiempoJugado = pTiempo;
        this.nota = pNota;
        this.aTrofeos = new Trofeo[180];
        this.iTrofeos = 0;
    }

    // Getter y setter
    public String getNombre(){
        return this.nombre;
    }

    public void setNombre(String pNom){
        this.nombre = pNom;
    }

    public boolean getPasado(){
        return this.pasado;
    }

    public int getTiempoJugado(){
        return this.tiempoJugado;
    }

    public boolean tienePlatino(){
        for (int i = 0; i < this.iTrofeos ; i++){
            if(!this.aTrofeos[i].getConseguido()){
                return false;
            }
        }

        return true;
    }

    public int sumarPuntos(){
        int acum = 0;
        for(int i = 0; i < this.iTrofeos ; i++){
            switch (this.aTrofeos[i].getTipo()) {
                case "Bronce":
                    acum++;
                    break;
                case "Plata":
                    acum += 3;
                    break;        
                default:
                    acum += 5;
                    break;
            }
        }
        if (this.tienePlatino()){
            acum += 10;
        }
        
        return acum;
    }
}