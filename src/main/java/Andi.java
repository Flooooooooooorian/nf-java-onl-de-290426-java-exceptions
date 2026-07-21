class Andi {
    static String lieferPizza() {
        System.out.println("Andi: Ich fahre zu Bella");
        String pizza;

//        try {
            pizza = Bella.machPizza();
//        }
//        catch (OfenKaputtException exception) {
//            pizza = "Pizza von anderer Pizzeria";
//        }

        System.out.println("Andi: Liefere fertige Pizza aus");
        return pizza;
    }
}
