class Bella {
    static String machPizza() throws OfenKaputtException {
        System.out.println("Bella: Ich belege die Pizza");
        String pizza = "margherita Pizza";

        String gebackenePizza;

//        try {
            gebackenePizza = SuperOfen2000.backe(pizza);
//        }
//        catch (OfenKaputtException exception) {
//            gebackenePizza = "In der Pfanne gebratene " + pizza;
//            System.out.println("Pizza in der Pfanne");
//        }

        String fertigePizza = gebackenePizza + " im Karton";
        System.out.println("Bella: Hier die fertige Pizza!");
        return fertigePizza;
    }
}
