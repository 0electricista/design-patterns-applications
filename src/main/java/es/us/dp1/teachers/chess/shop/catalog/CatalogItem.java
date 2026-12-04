package es.us.dp1.teachers.chess.shop.catalog;

import org.jpatterns.gof.CompositePattern;

@CompositePattern.Component
public interface CatalogItem {

    String getName();

    double getPrice();

    int countProducts();
}
