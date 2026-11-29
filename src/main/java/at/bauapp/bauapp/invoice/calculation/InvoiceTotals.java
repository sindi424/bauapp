package at.bauapp.bauapp.invoice.calculation;

import java.math.BigDecimal;

public record InvoiceTotals(

        BigDecimal net,    // Nettobetrag, e.g. 800.00
        BigDecimal vat,    // USt. (20 %), e.g. 160.00
        BigDecimal gross   // Gesamtsumme, e.g. 960.00

) {


}
