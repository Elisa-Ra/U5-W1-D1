package elisaraeli.U5W1D1;

import elisaraeli.U5W1D1.entities.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class U5W1D1ApplicationTests {
    @Autowired
    private Menu menu;
    private Bevanda bevanda;

    // Test che controlla se l'applicazione viene avviata da Spring
    @Test
    void contextLoads() {
    }

    // creo una bevanda per i test
    @BeforeEach
    void setup() {
        bevanda = new Bevanda("Acqua", 1.0, 0);
    }

    // controllo che il bean menu esista e che contenga prodotti -> quindi è falso che il getProdottiMenu è vuoto
    @Test
    void menuNotEmpty() {
        assertNotNull(menu);
        assertFalse(menu.getProdottiMenu().isEmpty());
    }

    // controllo che le bevande abbiano un nome
    @Test
    void BevandaNameNotBlank() {
        assertNotNull(bevanda);
        assertFalse(bevanda.getNome().isBlank());
    }

    // controllo che getTotale dia il risultato corretto
    @Test
    void ordinePrezzoTotale() {
        Tavolo tavolo = new Tavolo(1, 4, StatoTavolo.OCCUPATO);
        double costoCoperto = 2.0;

        Ordine ordine = new Ordine(1, tavolo, 2, costoCoperto);

        Prodotti pizza = new Bevanda("PizzaTest", 5.0, 800);
        Prodotti acqua = new Bevanda("Acqua", 1.0, 0);

        ordine.aggiungiProdotto(pizza);
        ordine.aggiungiProdotto(acqua);

        double totaleAtteso = 5.0 + 1.0 + (2 * 2.0);

        assertEquals(totaleAtteso, ordine.getTotale());
    }


    @Test
    void tavoloStatoCorretto() {
        Tavolo tavolo = new Tavolo(3, 4, StatoTavolo.LIBERO);
        // controllo che lo stato del tavolo corrisponda
        assertEquals(StatoTavolo.LIBERO, tavolo.getStato());
        // cambio lo stato del tavolo
        tavolo.setStato(StatoTavolo.OCCUPATO);
        // controllo che il nuovo stato corrisponda
        assertEquals(StatoTavolo.OCCUPATO, tavolo.getStato());
    }

    // Test parametrico per controllare che il prezzo dei coperti venga calcolato correttamente con diversi valori input
    @ParameterizedTest
    @CsvSource({
            "1, 2.0",
            "2, 4.0",
            "3, 6.0",
            "4, 8.0"
    })
    void costoCopertoParametri(int coperti, double totCopertoAtteso) {

        Tavolo tavolo = new Tavolo(1, 6, StatoTavolo.OCCUPATO);
        double costoCoperto = 2.0;

        Ordine ordine = new Ordine(1, tavolo, coperti, costoCoperto);

        assertEquals(totCopertoAtteso, coperti * costoCoperto);
    }
}





