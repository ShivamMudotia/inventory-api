package lab.sample;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Map;
import org.junit.jupiter.api.Test;

class InventoryStockReportTest {
    @Test
    void includesProvidedFieldsAndLabelsMissingFields() {
        assertEquals(8, InventoryStockReport.sampleBatchSize());

        Map<String, String> fields = Map.of("sku", "example-123");

        assertEquals("Inventory receipt", InventoryStockReport.receipt(fields).lines().findFirst().orElseThrow());
        assertEquals("Sku: example-123", InventoryStockReport.receipt(fields).lines().skip(1).findFirst().orElseThrow());

        String result = InventoryAdjustmentReport.adjustment(fields);
        assertEquals("Inventory adjustment", result.lines().findFirst().orElseThrow());
        assertEquals("Warehouse: Not supplied", result.lines().skip(2).findFirst().orElseThrow());
    }
}
