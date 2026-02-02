package elisaraeli.U5W1D1.entities;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
public class Menu {
    private List<Prodotti> prodottiMenu = new ArrayList<>();

    public void addProdotto(Prodotti prodotti) {
        prodottiMenu.add(prodotti);
    }
}
