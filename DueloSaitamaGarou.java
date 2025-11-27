public class DueloSaitamaGarou {
    public static void main(String[] args) {
        // Personajes
        personaje saitama = new heroe("Saitama", 1000, 500.0);
        personaje garou = new villano("Garou", 800, 600.0);
        personaje DiosDesconocido = new regaloDelGuion("El dios desconocido", 0, 100.0); 

        System.out.println("--- Duelo Final: Saitama vs Garou ---");
        saitama.mostrarEstado();
        garou.mostrarEstado();
        System.out.println("-------------------------------------");

        
        System.out.println("\nGarou asalta a Saitama:");
        garou.atacar(saitama);
        saitama.mostrarEstado();

        
        
        System.out.println("\n¡Intervención del Guion!");
        DiosDesconocido.atacar(garou); 
        garou.mostrarEstado();
        System.out.println("\nSaitama contraataca con un Puño Normal:");
        saitama.atacar(garou);
        garou.mostrarEstado();

        
        if (garou.getVida() > 0) {
            System.out.println("\n¡Puño Serio!");
            saitama.atacar(garou);
            garou.mostrarEstado();
        }

        System.out.println("--- Fin del Duelo ---");
        
        if (garou.getVida() <= 0) {
            System.out.println("Resultado: Garou, a pesar del Guion, ha caído ante la diferencia de poder.");
        } else {
            System.out.println("Resultado: La pelea se detiene, Garou está exhausto.");
        }
    }
}