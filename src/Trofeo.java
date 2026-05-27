public class Trofeo{
    private String nombre;
    private String desc;
    private String tipo;
    private boolean conseguido;

    public Trofeo(String pNombre, String pDesc, String pTipo, boolean pCons){
        this.nombre = pNombre;
        this.desc = pDesc;

        // Tenemos que comprobar el tipo
        if(pTipo == "Plata" || pTipo == "Oro" ){
            this.tipo = pTipo;
        } else {
            this.tipo = "Bronce";
        }
        
        this.conseguido = pCons;
    }

    public boolean getConseguido(){
        return this.conseguido;
    }

    public String getTipo(){
        return this.tipo;
    }
}