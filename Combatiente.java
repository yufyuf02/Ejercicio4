// Clase "Combatiente", base para los jugadores y enemigos que tienen atributos y métodos comunes.

public abstract class Combatiente {             // Hay que hacerla "abstract" para hacer las clases "herencia" (subclases) de esta
    private String nombre;
    private int vida;
    private int vidaMax;
    private int ataque;
    
    // Constructor
    public Combatiente(String nombre, int vida, int ataque) {
        this.nombre = nombre;
        this.vidaMax = 100;                     // El máximo de vida posible
        this.vida = Math.min(vida, 100);        // No puede empezar con más de 100
        this.ataque = ataque;
    }
    
    // Getters
    public String getNombre() { return nombre; }
    public int getVida() { return vida; }
    public int getVidaMax() { return vidaMax; }
    public int getAtaque() { return ataque; }
    
    // Setters con validación
    public void setVida(int vida) { 
        this.vida = Math.max(0, Math.min(vida, 100));       // Vida entre 0 y 100
    }
    public void setVidaMax(int vidaMax) {
        this.vidaMax = Math.min(vidaMax, 100);              // Máximo 100
    }
    public void setAtaque(int ataque) {
        this.ataque = Math.max(0, ataque);
    }
    
    // Métodos generales
    public boolean estaVivo() {
        return vida > 0;
    }
    public String getStatus() {
        return nombre + " - Vida: " + vida + "/" + vidaMax;
    }
    
    // Métodos abstractos para las subclases
    public String atacar(Combatiente objetivo) {
        objetivo.setVida(objetivo.getVida() - this.ataque);
        return this.nombre + " ataca a " + objetivo.getNombre() + " (Daño: " + this.ataque + ")";
    }
    public abstract String habEsp(Combatiente objetivo);
    public abstract String mensajeInicio();
    public abstract String mensajeMuerte();
    public abstract String mensajeVictoria();
}