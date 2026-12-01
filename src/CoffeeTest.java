public class CoffeeTest {
    public static void main(String[] args) {

        CoffeeMaker maker = new CoffeeMaker();
        DrinkCoffee drinkCoffee = new DrinkCoffee();

        for (int i = 0; i < 4; i++) {
            Coffee coffee = maker.makeCoffee();

            System.out.println("--------------------");
            System.out.println("--------------------");
            System.out.println("CAFEAUA NUMARUL " +  (i + 1));
            try {
                drinkCoffee.drinkCoffee(coffee);
            } catch (TemperatureException e){
                System.out.println("Exceptie T: " + e.getMessage() + " \ntemperatura: " +  e.getT());
            } catch (ConcentrationException e){
                System.out.println("Exceptie C: " + e.getMessage() + " \nconcentratia: " +  e.getC());
            } finally {
                System.out.println("Aparatul de cafea s-a oprit ...");
            }







        }

    }
}
