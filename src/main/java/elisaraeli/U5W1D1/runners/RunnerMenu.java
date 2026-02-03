package elisaraeli.U5W1D1.runners;

import elisaraeli.U5W1D1.entities.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class RunnerMenu implements CommandLineRunner {

    private final Menu menu;
    private final Double costoCoperto;

    public RunnerMenu(Menu menu, Double costoCoperto) {
        this.menu = menu;
        this.costoCoperto = costoCoperto;
    }

    @Override
    public void run(String... args) throws Exception {

        System.out.println("MENU DELLA PIZZERIA EPIPIZZA");

        // PIZZE
        System.out.println("\nPIZZE:");
        for (Prodotti p : menu.getProdottiMenu()) {
            if (p instanceof Pizza) {
                System.out.println("- " + p.getNome() + " (€" + p.getPrezzo() + ")");
            }
        }

        // TOPPINGS
        System.out.println("\nTOPPINGS:");
        for (Prodotti p : menu.getProdottiMenu()) {
            if (p instanceof Topping) {
                System.out.println("- " + p.getNome() + " (€" + p.getPrezzo() + ") - " + p.getCalorie() + " kcal");
            }
        }

        // BEVANDE
        System.out.println("\nBEVANDE:");
        for (Prodotti p : menu.getProdottiMenu()) {
            if (p instanceof Bevanda) {
                System.out.println("- " + p.getNome() + " (€" + p.getPrezzo() + ")");
            }
        }

        // Creazione tavolo
        Tavolo tavolo = new Tavolo(1, 6, StatoTavolo.OCCUPATO);

        // Creazione ordine
        Ordine ordine = new Ordine(1, tavolo, 4, costoCoperto);

        // Aggiungo i prodotti
        for (Prodotti p : menu.getProdottiMenu()) {
            if (p instanceof Pizza && p.getNome().equals("Pizza salame")) {
                ordine.aggiungiProdotto(p);
            }
            if (p instanceof Bevanda && p.getNome().contains("Vino")) {
                ordine.aggiungiProdotto(p);
            }
        }

        // STAMPO
        System.out.println("\nECCO L'ORDINE:");
        System.out.println("Numero ordine: " + ordine.getNumeroOrdine());
        System.out.println("Tavolo: " + ordine.getTavolo().getNumero());
        System.out.println("Coperti: " + ordine.getNumeroCoperti());
        System.out.println("Ora: " + ordine.getOraAcquisizione());
        System.out.println("Totale: €" + ordine.getTotale());
    }
}
