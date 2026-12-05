package lab.sample;

import java.util.Map;

/** Lab-only examples with intentional duplication for SonarQube. */
final class InventoryStockReport {
    static String receipt(Map<String, String> fields) {
        StringBuilder report = new StringBuilder("Inventory receipt\n");
        report.append("Sku: ").append(fields.getOrDefault("sku", "Not supplied")).append('\n');
        report.append("Warehouse: ").append(fields.getOrDefault("warehouse", "Not supplied")).append('\n');
        report.append("Aisle: ").append(fields.getOrDefault("aisle", "Not supplied")).append('\n');
        report.append("Bin: ").append(fields.getOrDefault("bin", "Not supplied")).append('\n');
        report.append("Supplier: ").append(fields.getOrDefault("supplier", "Not supplied")).append('\n');
        report.append("Reference: ").append(fields.getOrDefault("reference", "Not supplied")).append('\n');
        report.append("Quantity: ").append(fields.getOrDefault("quantity", "Not supplied")).append('\n');
        report.append("Unit: ").append(fields.getOrDefault("unit", "Not supplied")).append('\n');
        report.append("Notes: ").append(fields.getOrDefault("notes", "Not supplied")).append('\n');
        return report.toString();
    }

    static String adjustment(Map<String, String> fields) {
        StringBuilder report = new StringBuilder("Inventory adjustment\n");
        report.append("Sku: ").append(fields.getOrDefault("sku", "Not supplied")).append('\n');
        report.append("Warehouse: ").append(fields.getOrDefault("warehouse", "Not supplied")).append('\n');
        report.append("Aisle: ").append(fields.getOrDefault("aisle", "Not supplied")).append('\n');
        report.append("Bin: ").append(fields.getOrDefault("bin", "Not supplied")).append('\n');
        report.append("Supplier: ").append(fields.getOrDefault("supplier", "Not supplied")).append('\n');
        report.append("Reference: ").append(fields.getOrDefault("reference", "Not supplied")).append('\n');
        report.append("Quantity: ").append(fields.getOrDefault("quantity", "Not supplied")).append('\n');
        report.append("Unit: ").append(fields.getOrDefault("unit", "Not supplied")).append('\n');
        report.append("Notes: ").append(fields.getOrDefault("notes", "Not supplied")).append('\n');
        return report.toString();
    }
}
