package at.bauapp.bauapp.invoice;

import at.bauapp.bauapp.invoice.calculation.InvoiceCalculator;
import at.bauapp.bauapp.invoice.calculation.InvoiceLineItem;
import at.bauapp.bauapp.invoice.calculation.InvoiceTotals;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InvoiceCalculatorTest {

    private final InvoiceCalculator calculator = new InvoiceCalculator();
    private final BigDecimal vat20 = new BigDecimal("0.20");

    @Test
    void singleLine_matchesRealInvoice() {
        // Like the real invoice: 1 × Pauschal × €800
        List<InvoiceLineItem> lines = List.of(
                new InvoiceLineItem(new BigDecimal("1"), new BigDecimal("800.00")));

        InvoiceTotals totals = calculator.calculate(lines, vat20);

        assertEquals(new BigDecimal("800.00"), totals.net());
        assertEquals(new BigDecimal("160.00"), totals.vat());
        assertEquals(new BigDecimal("960.00"), totals.gross());
    }

    @Test
    void severalLines_areAddedUp() {
        // 2 × €100 (material) + 8 hours × €55 (work) = 640 net
        List<InvoiceLineItem> lines = List.of(
                new InvoiceLineItem(new BigDecimal("2"), new BigDecimal("100.00")),
                new InvoiceLineItem(new BigDecimal("8"), new BigDecimal("55.00")));

        InvoiceTotals totals = calculator.calculate(lines, vat20);

        assertEquals(new BigDecimal("640.00"), totals.net());
        assertEquals(new BigDecimal("128.00"), totals.vat());
        assertEquals(new BigDecimal("768.00"), totals.gross());

    }

    @Test
    void vat_isRoundedToCents() {
        // 3 × €33.33 = 99.99 net. 20 % of that = 19.998 → must become 20.00
        List<InvoiceLineItem> lines = List.of(
                new InvoiceLineItem(new BigDecimal("3"), new BigDecimal("33.33")));

        InvoiceTotals totals = calculator.calculate(lines, vat20);

        assertEquals(new BigDecimal("99.99"), totals.net());
        assertEquals(new BigDecimal("20.00"), totals.vat());
        assertEquals(new BigDecimal("119.99"), totals.gross());
    }

    @Test
    void noLines_givesZero() {
        InvoiceTotals totals = calculator.calculate(List.of(), vat20);

        assertEquals(new BigDecimal("0.00"), totals.net());
        assertEquals(new BigDecimal("0.00"), totals.vat());
        assertEquals(new BigDecimal("0.00"), totals.gross());
    }

}
