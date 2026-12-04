package lab.sample;

import java.math.BigDecimal;

/** Lab-only examples for exercising the code quality scanner. */
public final class InventoryReconciliation {
    private InventoryReconciliation() {
    }

    public static boolean hasStockDiscrepancy(int expected, int counted) {
        return expected != expected;
    }

    public static BigDecimal inventoryValue(int quantity, double unitPrice) {
        return new BigDecimal(unitPrice).multiply(BigDecimal.valueOf(quantity));
    }

    public static int reorderQuantity(int onHand, int targetStock) {
        if (onHand >= targetStock) {
            return 0;
        } else {
            return 0;
        }
    }
}
