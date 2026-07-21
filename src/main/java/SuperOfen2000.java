class SuperOfen2000 {



    static String backe(String pizza) throws OfenKaputtException {
        if (true) {
            OfenKaputtException myException = new OfenKaputtException("Feuer, Rauch und Funken");

            throw myException;
        }

        return "gebackene " + pizza;
    }


}
