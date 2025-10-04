// "Osote", subclase de "Osito" (subclase de "Combatiente"), enemigo "jefe"

public class Osote extends Osito {

    private boolean furiOsa = false;

    public Osote(String nombre) {
        super(nombre);
        setVida(80);
        setAtaque(15);    // Más fuerte
    }

    @Override
    public String habEsp(Combatiente objetivo) {
        // Habilidad normal + habilidad "jefe"
        super.habEsp(objetivo);  // Habilidad normal de curarse
        
        furiOsa = true;
        return "¡" + getNombre() + " activa FURIOSA! (¡El próximo ataque será doble!)";
    }

    @Override
    public String atacar(Combatiente objetivo) {
        int danio = getAtaque();
        if (furiOsa) {
            danio *= 2;
            System.out.println("¡Uy!");
            furiOsa = false;
        }
        objetivo.setVida(objetivo.getVida() - danio);
        return getNombre() + " ataca con todo su peso a " + objetivo.getNombre() + " (Daño: " + danio + ")";
    }

    // Mensajes
    @Override
    public String mensajeInicio() {
        return "¡" + getNombre() + " emerge de la oscuridad!";
    }
    @Override
    public String mensajeMuerte() {
        return "¡" + getNombre() + " regresa a la oscuridad...!";
    }
}