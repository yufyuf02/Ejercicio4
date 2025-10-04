// "Explorador" es una de las dos subclases de "Jugador" (que es subclase de "Combatiente")

public class Explorador extends Jugador {

    private boolean turnoExtra = false; // Empieza con la "habEsp" desactivada

    public Explorador(String nombre) {
        // Vida y ataque normales (max. 100); alta cantidad de items (max. 5)
        super(nombre, 75, 15, 5);
    }

    // "@Override" es una anotación para indicar que estamos reescribiendo sobre un método de la clase
    // El compilador verifica que (1)exista el la clase padre, (2)la firma sea identica y que (3)sea realmente una sobrescritura.
    @Override
    public String atacar(Combatiente objetivo) {
        objetivo.setVida(objetivo.getVida() - getAtaque());
        return "¡" + getNombre() + " ataca a " + objetivo.getNombre() + "!" + " (Daño: " + getAtaque() + ")";
    }

    @Override
    public String habEsp(Combatiente objetivo) {
        turnoExtra = true;
        return getNombre() + " activa su habilidad. ¡DETERMINACIÓN DESCANSADA! (Obtuvo un ataque adicional.)";
    }

    // Método para la habEsp "DETERMINACIÓN DESCANSADA" (turno extra)
    public boolean tieneTurnoExtra() {
        if (turnoExtra) {
            turnoExtra = false;         // Usa el ticket del turno extra
            return true;                // Manda que sí tiene turno extra
        }
        return false;
    }

    // Mensajes
    @Override
    public String mensajeInicio() {
        return "¡" + getNombre() + " entra desapercibid@ a la batalla!";
    }
    @Override
    public String mensajeMuerte() {
        return "¡" + getNombre() + " exhala su último suspiro...!";
    }
    @Override
    public String mensajeVictoria() {
        return "¡" + getNombre() + " celebra con una parrillada completa!";
    }
}