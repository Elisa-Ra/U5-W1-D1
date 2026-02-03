package elisaraeli.U5W1D1.runners;

import elisaraeli.U5W1D1.entities.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class RunnerMenu implements CommandLineRunner {

    private final Menu menu;
    private final Double costoCoperto;

    public RunnerMenu(Menu menu, Double costoCoperto) {
        this.menu = menu;
        this.costoCoperto = costoCoperto;
    }

    @Override
    public void run(String... args) throws Exception {

        log.info("MENU DELLA PIZZERIA EPIPIZZA");
        // PIZZE
        log.info("\nPIZZE: ");
        for (Prodotti p : menu.getProdottiMenu()) {
            if (p instanceof Pizza) {
                log.info("- {} (€{})", p.getNome(), p.getPrezzo());
            }
        }
        // TOPPINGS
        log.info("\nTOPPINGS: ");
        for (Prodotti p : menu.getProdottiMenu()) {
            if (p instanceof Topping) {
                log.info("- {} (€{}) - {} kcal", p.getNome(), p.getPrezzo(), p.getCalorie());
            }
        }
        // BEVANDE
        log.info("\nBEVANDE: ");
        for (Prodotti p : menu.getProdottiMenu()) {
            if (p instanceof Bevanda) {
                log.info("- {} (€{})", p.getNome(), p.getPrezzo());
            }
        }

        // Creazione tavolo
        Tavolo tavolo = new Tavolo(1, 6, StatoTavolo.OCCUPATO);

        // Creazione ordine
        Ordine ordine = new Ordine(1, tavolo, 4, costoCoperto);

        // Aggiunta prodotti
        for (Prodotti p : menu.getProdottiMenu()) {
            if (p instanceof Pizza && p.getNome().equals("Pizza salame")) {
                ordine.aggiungiProdotto(p);
            }
            if (p instanceof Bevanda && p.getNome().contains("Vino")) {
                ordine.aggiungiProdotto(p);
            }
        }

        log.info("\nECCO L'ORDINE: ");
        log.info("Numero ordine: {}", ordine.getNumeroOrdine());
        log.info("Tavolo: {}", ordine.getTavolo().getNumero());
        log.info("Coperti: {}", ordine.getNumeroCoperti());
        log.info("Ora: {}", ordine.getOraAcquisizione());
        log.info("Totale: €{}", ordine.getTotale());
    }
}

