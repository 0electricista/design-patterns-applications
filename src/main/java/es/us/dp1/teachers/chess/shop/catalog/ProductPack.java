package es.us.dp1.teachers.chess.shop.catalog;

import java.util.ArrayList;
import java.util.List;

import org.jpatterns.gof.CompositePattern;

@CompositePattern.Composite
public class ProductPack implements CatalogItem {

    private static final double PACK_DISCOUNT = 0.9;

    private final String name;
    private final List<CatalogItem> items = new ArrayList<>();

    public ProductPack(String name) {
        this.name = name;
    }

    public void add(CatalogItem item) {
        items.add(item);
    }

    public void remove(CatalogItem item) {
        items.remove(item);
    }

    public List<CatalogItem> getItems() {
        return List.copyOf(items);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        return items.stream().mapToDouble(CatalogItem::getPrice).sum() * PACK_DISCOUNT;
    }

    @Override
    public int countProducts() {
        return items.stream().mapToInt(CatalogItem::countProducts).sum();
    }
}
