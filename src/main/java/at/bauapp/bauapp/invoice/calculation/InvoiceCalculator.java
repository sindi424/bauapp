package at.bauapp.bauapp.invoice.calculation;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.List;

public class InvoiceCalculator {

    public InvoiceTotals calculate(List<InvoiceLineItem> lines, BigDecimal vatRate) {

        // 1. Start with a net total of zero
        BigDecimal netTotal = BigDecimal.ZERO;

        // 2. Go through every line (a for loop, like in your time entry service)

        for (InvoiceLineItem line : lines) {

            // - line net = quantity times unit price
            BigDecimal lineNet = line.quantity().multiply(line.unitPrice());
            //    - add it to the net total
            netTotal = netTotal.add(lineNet);


        }
// 3. Round the net total to 2 decimals
        BigDecimal netTotalRounded = netTotal.setScale(2,RoundingMode.HALF_UP);

        // 4. VAT = net total times the VAT rate, rounded to 2 decimals
        BigDecimal vat= netTotalRounded.multiply(vatRate).setScale(2,RoundingMode.HALF_UP);

        // 5. Gross = net + VAT
        BigDecimal gross=netTotalRounded.add(vat);

        // 6. Give back all three in an InvoiceTotals
        return new InvoiceTotals(netTotalRounded,vat,gross);
    }
}
