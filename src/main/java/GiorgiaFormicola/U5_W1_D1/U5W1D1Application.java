package GiorgiaFormicola.U5_W1_D1;

import GiorgiaFormicola.U5_W1_D1.entities.Drink;
import GiorgiaFormicola.U5_W1_D1.entities.Menu;
import GiorgiaFormicola.U5_W1_D1.entities.Pizza;
import GiorgiaFormicola.U5_W1_D1.entities.Topping;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class U5W1D1Application {

    public static void main(String[] args) {
        SpringApplication.run(U5W1D1Application.class, args);

        Drink lemonade = new Drink("lemonade", 128, 1.29, 0.33, 0);
        Drink water = new Drink("water", 0, 1.29, 0.5, 0);
        Drink wine = new Drink("wine", 607, 7.49, 0.75, 13);

        List<Drink> drinksList = new ArrayList<>(List.of(lemonade, water, wine));

        Topping tomato = new Topping("tomato", 20, 0);
        Topping cheese = new Topping("cheese", 92, 0.69);
        Topping ham = new Topping("ham", 35, 0.99);
        Topping onions = new Topping("onions", 22, 0.69);
        Topping pineapple = new Topping("pineapple", 24, 0.79);
        Topping salami = new Topping("salami", 86, 0.99);

        List<Topping> toppingsList = new ArrayList<>(List.of(tomato, cheese, ham, onions, pineapple, salami));

        Pizza margheritaPizza = new Pizza(1104, 4.99, new ArrayList<>(List.of(tomato, cheese)));
        Pizza hawaiianPizza = new Pizza(1024, 6.49, new ArrayList<>(List.of(tomato, cheese, ham, pineapple)));
        Pizza salamiPizza = new Pizza(1160, 5.99, new ArrayList<>(List.of(tomato, cheese, salami)));

        List<Pizza> pizzasList = new ArrayList<>(List.of(margheritaPizza, hawaiianPizza, salamiPizza));

        Menu menu = new Menu(pizzasList, toppingsList, drinksList);

        menu.print();

    }

}
