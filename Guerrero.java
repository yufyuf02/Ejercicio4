// "Guerrero" es una de las dos subclases de "Jugador" (que es subclase de "Combatiente")

public class Guerrero extends Jugador {
    
    private boolean atkDoble = false;  // Empieza con la "habEsp" desactivada

    public Guerrero(String nombre) {
        // Vida y ataque altos (max. 100); baja cantidad de items (max. 5)
        super(nombre, 100, 25, 2);
    }

    // "@Override" es una anotación para indicar que estamos reescribiendo sobre un método de la clase
    // El compilador verifica que (1)exista el la clase padre, (2)la firma sea identica y que (3)sea realmente una sobrescritura.
    @Override
    public String atacar(Combatiente objetivo) {
        int danio = getAtaque();
        if (atkDoble) {
            danio *= 2;                 // Ataque duplicado
            atkDoble = false;           // Solo dura un turno
        }
        objetivo.setVida(objetivo.getVida() - danio);
        return "¡" + getNombre() + " ataca a " + objetivo.getNombre() + "!" + " (Daño " + danio + ")";
    }

    @Override
    public String habEsp(Combatiente objetivo) {
        atkDoble = true;
        return getNombre() + " activa su habilidad. ¡MALDICIÓN DE OUKEN! (El próximo ataque será doble.)";
    }

    // Mensajes
    @Override
    public String mensajeInicio() {
        return "¡" + getNombre() + " entra en batalla! Se nota será un combatiente formidable.";
    }
    @Override
    public String mensajeMuerte() {
        return "¡" + getNombre() + " cae! Su espada es lo último en tocar el suelo.";
    }
    @Override
    public String mensajeVictoria() {
        return "¡" + getNombre() + " alza su espada hacia el cielo!";
    }
}
