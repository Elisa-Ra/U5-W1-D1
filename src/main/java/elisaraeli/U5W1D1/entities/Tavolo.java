package elisaraeli.U5W1D1.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Tavolo {
    private int numero;
    private int maxCoperti;
    private StatoTavolo stato;
}

