package elisaraeli.U5W1D1.config;

import elisaraeli.U5W1D1.entities.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ConfigClass {
    @Value("${coperto.costo}")
    private double costoCoperto;

    /// //////// TOPPINGS ///////////
    @Bean
    public Topping Formaggio() {
        return new Topping("Formaggio", 0.69, 92);
    }

    @Bean
    public Topping Prosciutto() {
        return new Topping("Prosciutto", 0.99, 35);
    }

    @Bean
    public Topping Cipolla() {
        return new Topping("Cipolla", 0.69, 22);
    }

    @Bean
    public Topping Ananas() {
        return new Topping("Ananas", 0.79, 24);
    }

    @Bean
    public Topping Salame() {
        return new Topping("Salame", 0.99, 86);
    }

    /// //////// PIZZE ///////////
    @Bean
    public Pizza margherita() {
        return new Pizza();
    }

    @Bean
    public Pizza hawaiana(
            @Qualifier("Prosciutto") Topping prosciutto,
            @Qualifier("Ananas") Topping ananas) {
        return new Pizza("Pizza hawaiana", List.of(prosciutto, ananas));
    }

    @Bean
    public Pizza salame(@Qualifier("Salame") Topping salame) {
        return new Pizza("Salame", List.of(salame));
    }

    /// //////// BEVANDE ///////////

    @Bean
    public Bevanda limonata() {
        return new Bevanda("Limonata (0.33l)", 1.29, 128);
    }

    @Bean
    public Bevanda acqua() {
        return new Bevanda("Acqua (0.5l)", 1.29, 0);
    }

    @Bean
    public Bevanda vino() {
        return new Bevanda("Vino (0.75l, 13%)", 7.49, 607);
    }

    /// //////// MENU ///////////
    @Bean
    public Menu menu(List<Prodotti> products) {
        Menu menu = new Menu();
        for (Prodotti p : products) {
            menu.addProdotto(p);
        }
        return menu;
    }

    @Bean
    public Double costoCoperto() {
        return costoCoperto;
    }

}
