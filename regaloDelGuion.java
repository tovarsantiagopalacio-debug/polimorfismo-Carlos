public class regaloDelGuion extends personaje {
    public regaloDelGuion(String nombre, int poder, double vida) {
        super(nombre, poder, vida);
    }

    @Override
    public void atacar(personaje aliado) {
        double curacionVida = 50.0; 
        
        System.out.println(getNombre() + " regala un poder de la nada (+"+curacionVida+" Vida)");
        
        aliado.setVida(aliado.getVida() + curacionVida);
        
        if (aliado.getVida() < 0)
            aliado.setVida(0);
    }
}