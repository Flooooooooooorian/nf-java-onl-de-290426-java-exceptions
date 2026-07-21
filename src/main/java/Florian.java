import java.io.IOException;

class Florian {
    public static void main(String[] args) {
        System.out.println("Florian: Ich will eine Pizza");
//        try {
            String pizza = Andi.lieferPizza();
//        }
//        catch (OfenKaputtException exception) {
//
//        }
        System.out.println("Florian: Ich esse " + pizza);
        System.out.println("Florian: Ich bin satt, jetzt arbeite ich weiter...");
    }
}
