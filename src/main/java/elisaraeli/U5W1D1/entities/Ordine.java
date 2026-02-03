package elisaraeli.U5W1D1.entities;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
public class Ordine {

    private int numeroOrdine;
    private StatoOrdine stato = StatoOrdine.IN_CORSO;
    private int numeroCoperti;
    private LocalDateTime oraAcquisizione;
    private Tavolo tavolo;
    private List<Prodotti> elementi = new ArrayList<>();
    private double costoCoperto;

    public Ordine(int numeroOrdine, Tavolo tavolo, int numeroCoperti, double costoCoperto) {
        this.numeroOrdine = numeroOrdine;
        this.tavolo = tavolo;
        this.numeroCoperti = numeroCoperti;
        this.costoCoperto = costoCoperto;
        this.oraAcquisizione = LocalDateTime.now();
    }

    public void aggiungiProdotto(Prodotti p) {
        elementi.add(p);
    }

    public double getTotale() {
        double totaleProdotti = 0;
        for (Prodotti p : elementi) {
            totaleProdotti += p.getPrezzo();
        }
        return totaleProdotti + (numeroCoperti * costoCoperto);
    }
}

