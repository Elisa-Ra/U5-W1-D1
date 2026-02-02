package elisaraeli.U5W1D1.entities;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public abstract class Prodotti {

    private String nome;
    private double prezzo;
    private int calorie;

}
