// "Osito", subclase de "Combatiente", enemigo básico

public class Osito extends Combatiente {
    public Osito(String nombre) {
        super(nombre, 50, 10);
    }

    @Override
    public String atacar(Combatiente objetivo) {
        objetivo.setVida(objetivo.getVida() - getAtaque());
        return "El osito " + getNombre() + " muerde chiquito a " + objetivo.getNombre() + " (Daño: " + getAtaque() + ")";
    }

    @Override
    public String habEsp(Combatiente objetivo) {
        setVida(getVida() + 20);
        // No puede curarse más que su vida máxima
        if (getVida() > getVidaMax()) {
            setVida(getVidaMax());
        }
        return "El osito " + getNombre() + " usa CHIBOLITA! (Se cura 20 puntos de vida.)";
    }

    // Mensajes
    @Override
    public String mensajeInicio() {
        return "¡Aparece " + getNombre() + " con unos ojotes y una cabezota suave!";
    }
    @Override
    public String mensajeMuerte() {
        return "¡" + getNombre() + " descansa hasta nuevo aviso...!";
    }
    @Override
    public String mensajeVictoria() {
        return "¡" + getNombre() + " da vueltas en la grama!";
    }
}