// Clase "Item"

public class Item {
    private String nombre;
    private String tipo;  // "salud", "ataque", "defensa", etc.
    private int potencia;
    private int usos;
    
    public Item(String nombre, String tipo, int potencia, int usos) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.potencia = potencia;
        this.usos = usos;
    }
    
    // Getters
    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public int getPotencia() { return potencia; }
    public int getUsosRestantes() { return usos; }
    
    // Usa el item sobre un combatiente
    public String usar(Combatiente objetivo) {

        // En caso que no tenga más de ese item:
        if (usos <= 0) {
            return "¡" + nombre + " no tiene usos restantes!";
        }
        
        usos--; // Resta 1; es "usosRestantes = usosRestantes - 1;"
        
        switch (tipo) {
            case "curacion": // Le adiciona la potencia a la vida del objetivo
                objetivo.setVida(objetivo.getVida() + potencia);
                return "¡" + objetivo.getNombre() + " recupera " + potencia + " puntos de vida!";
                
            case "ataque": // Aumenta el ataque del objetivo la cantidad de la potencia
                objetivo.setAtaque(objetivo.getAtaque() + potencia);
                return "¡" + objetivo.getNombre() + " aumenta su ataque en " + potencia + "!";
                
            case "vidaMax": // Aumenta la vida máxima la cantidad de la potencia
                objetivo.setVidaMax(objetivo.getVidaMax() + potencia);
                objetivo.setVida(objetivo.getVida() + potencia); // También cura
                return "¡" + objetivo.getNombre() + " aumenta su vida máxima en " + potencia + "!";
        }
        
        // Mostrar los usos restantes
        return "Usos restantes de " + nombre + ": " + usos;
    }

    // Mostrar los atributos del item
    public String mostrarInfo() {
        return nombre + " [" + tipo + "] - Potencia: " + potencia + " - Usos: " + usos + "\n";
    }
}