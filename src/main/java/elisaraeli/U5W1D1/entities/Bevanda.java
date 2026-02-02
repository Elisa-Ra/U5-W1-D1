package elisaraeli.U5W1D1.entities;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor

public class Bevanda extends Prodotti {
    public Bevanda(String nome, double prezzo, int calorie) {
        super(nome, prezzo, calorie);
    }
}