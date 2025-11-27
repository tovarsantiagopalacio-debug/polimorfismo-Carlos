public class villano extends personaje {
    public villano(String nombre, int poder, double vida) {
        super(nombre, poder, vida);
    }
    @Override
    public void atacar(personaje enemigo) {
        System.out.println(getNombre()+ " lanza puño con potencia de "+poder);
        enemigo.setVida(enemigo.getVida() - poder * 1.5); // Daño aumentado
        if (enemigo.getVida() < 0)
            enemigo.setVida(0);
        

    }
}