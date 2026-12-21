package at.bauapp.bauapp.invoice.calculation;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class InvoiceCalculator {

    public InvoiceTotals calculate(List<InvoiceLineItem> lines, BigDecimal vatRate) {

        BigDecimal netTotal = BigDecimal.ZERO;


        for (InvoiceLineItem line : lines) {

            BigDecimal lineNet = line.quantity().multiply(line.unitPrice());
            netTotal = netTotal.add(lineNet);


        }
        BigDecimal netTotalRounded = netTotal.setScale(2,RoundingMode.HALF_UP);

        BigDecimal vat= netTotalRounded.multiply(vatRate).setScale(2,RoundingMode.HALF_UP);

        BigDecimal gross=netTotalRounded.add(vat);

        return new InvoiceTotals(netTotalRounded,vat,gross);
    }
}
