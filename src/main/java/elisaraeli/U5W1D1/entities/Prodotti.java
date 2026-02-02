package elisaraeli.U5W1D1.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@AllArgsConstructor
public abstract class Prodotti {
    
    private String nome;
    private double prezzo;
    private int calorie;

}
