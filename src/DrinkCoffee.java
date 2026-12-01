public class DrinkCoffee {

    void drinkCoffee(Coffee coffee) throws TemperatureException, ConcentrationException {
        if(coffee.getTemp() > 65) {
            throw new TemperatureException(coffee.getTemp(), "Cafea ft fierbinte..O aruncam!");
        }

        if(coffee.getConc() > 53) {
            throw new ConcentrationException(coffee.getConc(), "Cafea cu concentratie mare..O aruncam!");
        }


    }

}
