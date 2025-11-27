public class personaje {
    protected String nombre;
    protected int poder;
    protected double vida;

    public personaje(String nombre, int poder, double vida) {
        this.nombre = nombre;
        this.poder = poder;
        this.vida = vida;
    }

    // Método que será sobreescrito (polimorfismo)
    public void atacar(personaje enemigo) {
        System.out.println(getNombre() + " ataca con un golpe básico ");
        enemigo.setVida(enemigo.getVida() - poder);
        if (enemigo.getVida() < 0)
            enemigo.setVida(0);
    }

    public void mostrarEstado() {
        System.out.println(getNombre() + " tiene " + getVida() + " puntos de vida.");
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setPoder(int poder) {
        this.poder = poder;
    }
    public void setVida(double vida) {
        this.vida = vida;
    }
    public String getNombre() {
        return nombre;
    }
    public int getPoder() {
        return poder;
    }
    public double getVida() {
        return vida;
    }
}