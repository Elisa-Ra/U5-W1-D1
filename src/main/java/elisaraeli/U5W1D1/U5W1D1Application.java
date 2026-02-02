package elisaraeli.U5W1D1;

import elisaraeli.U5W1D1.entities.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class U5W1D1Application {

    public static void main(String[] args) {

        ApplicationContext ctx = SpringApplication.run(U5W1D1Application.class, args);
        Menu menu = ctx.getBean(Menu.class);
        System.out.println("MENU EPI-PIZZA");
        // PIZZE
        System.out.println("PIZZE");
        for (Prodotti p : menu.getProdottiMenu()) {
            if (p instanceof Pizza) {
                System.out.println(p.getNome() + " - " + p.getPrezzo() + " € - " + p.getCalorie() + " kcal");
            }
        }

        System.out.println();
        // TOPPINGS
        System.out.println("TOPPINGS");
        for (Prodotti p : menu.getProdottiMenu()) {
            if (p instanceof Topping) {
                System.out.println(p.getNome() + " - " + p.getPrezzo() + " € - " + p.getCalorie() + " kcal");
            }
        }

        System.out.println();

        // BEVANDE
        System.out.println("BEVANDE");
        for (Prodotti p : menu.getProdottiMenu()) {
            if (p instanceof Bevanda) {
                System.out.println(p.getNome() + " - " + p.getPrezzo() + " € - " + p.getCalorie() + " kcal");
            }
        }

        System.out.println();


    }

}
