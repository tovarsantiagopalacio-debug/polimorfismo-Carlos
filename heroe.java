public class heroe extends personaje {
    public heroe(String nombre, int poder, double vida) {
        super(nombre, poder, vida);
    }

    @Override
    public void atacar(personaje enemigo) {
        System.out.println(getNombre() + " lanza un puño serio ");
        enemigo.setVida(enemigo.getVida() - poder * 1.5); // Doble daño
        if (enemigo.getVida() < 0)
            enemigo.setVida(0);
    }
}
