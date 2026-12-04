package es.us.dp1.teachers.chess.shop.catalog;

import org.jpatterns.gof.CompositePattern;

@CompositePattern.Leaf
public class SingleProduct implements CatalogItem {

    private final String name;
    private final double price;

    public SingleProduct(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public int countProducts() {
        return 1;
    }
}
