// "Jugador", subclase de "Combatiente"

import java.util.ArrayList;

public abstract class Jugador extends Combatiente {

    private int capItems;  // Capacidad de items
    private ArrayList<Item> items;
    
    public Jugador(String nombre, int vida, int ataque, int capItems) {
        super(nombre, vida, ataque);                // "super" usa el constructor de "Combatiente" y asigna los atributos sin escribir "this.nombre = nombre;" aquí
        this.capItems = capItems;                   // Atributo propio del jugador, no del constructor que son más generales
        this.items = new ArrayList<>();
        iniciarItems();
    }

    private void iniciarItems() {
        // Items iniciales según la clase
        if (this instanceof Guerrero) {
            items.add(new Item("Poción grande", "Salud", 30, 1));
            items.add(new Item("Daga escondida", "Ataque", 10, 1));
        } else if (this instanceof Explorador) {
            items.add(new Item ("Poción pequeña", "Salud", 15,2));
            items.add(new Item ("Arco pro", "Ataque", 20, 1));
        }
    }
    
    public ArrayList<Item> getItems() { return items; }
    public int getCapItems() { return capItems; }

    public String usarItem (int indice, Combatiente objetivo) {
        if (indice < 0 || indice >= items.size()) {
            return "¡Item no válido!";
        }
        return items.get(indice).usar(objetivo);
    }

    public String mostrarItems() {
        StringBuilder info = new StringBuilder();
        info.append("*** ITEMS DISPONIBLES ***\n");
        for (int i = 0; i < items.size(); i++) {
            info.append ((i + 1) + ". " + items.get(i).mostrarInfo());
        }
        return info.toString();
    }

    // Para obtener un item específico
    public Item getItem(int indice) {
        if (indice >= 0 && indice < items.size()) {
            return items.get(indice);
        }
        return null;
    }

    public int getCantItems() {
        return items.size();
    }
}