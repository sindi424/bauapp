package at.bauapp.bauapp.invoice.calculation;

import java.math.BigDecimal;

public record InvoiceLineItem(

        BigDecimal quantity,  // how many: 1 (Pauschal), or 8 (hours)
        BigDecimal unitPrice // net price per unit, e.g. 800.00
) {


}


