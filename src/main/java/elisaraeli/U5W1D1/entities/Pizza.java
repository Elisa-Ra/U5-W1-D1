package elisaraeli.U5W1D1.entities;

import java.util.ArrayList;
import java.util.List;

public class Pizza extends Prodotti {
    private List<Topping> toppings = new ArrayList<>();

    public Pizza() {
        super("Margherita", 4.99, 1104);
    }

    public Pizza(String nome, List<Topping> toppings) {
        super(nome, 4.99, 1104);
        this.toppings = new ArrayList<>();
        for (Topping t : toppings) {
            addTopping(t);
        }
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
        setPrezzo(getPrezzo() + topping.getPrezzo());
        setCalorie(getCalorie() + topping.getCalorie());
    }
}
