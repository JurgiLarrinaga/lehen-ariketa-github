package ud6.maltuna.eus;
/** Txartela behin bakarrik erabiltzen uzten du.
 * @version 1.0
 */
public class Ariketa9 {

    private boolean aktibo = true;

    /** Programa nagusia.
     * @param args Programa abiarazteko datuak
     */
    public static void main(String[] args) {
        Ariketa9 txartela = new Ariketa9();

        try {
            txartela.erabili();
            txartela.erabili();

        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Programa amaitu da.");
        }
    }

    /** Txartela erabiltzen du. */
    public void erabili() {
        if (!aktibo) {
            throw new IllegalStateException("Txartela jada erabilita dago.");
        }

        System.out.println("Txartela erabilita.");
        aktibo = false;
    }
}