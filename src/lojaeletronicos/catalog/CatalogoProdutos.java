package lojaeletronicos.catalog;

import lojaeletronicos.model.Laptop;
import lojaeletronicos.model.Produto;
import lojaeletronicos.model.Smartphone;
import lojaeletronicos.model.TV;

import java.util.ArrayList;
import java.util.List;

public class CatalogoProdutos {

    public static List<Produto> getCatalogo() {
        List<Produto> catalogo = new ArrayList<>();

        // Smartphones
        catalogo.add(new Smartphone("Samsung", "Galaxy S24 Ultra", 6999.00, 6.8, 12, 512, 200));
        catalogo.add(new Smartphone("Apple", "iPhone 15", 5499.00, 6.1, 6, 128, 48));
        catalogo.add(new Smartphone("Motorola", "Edge 40 Pro", 3299.00, 6.7, 12, 256, 50));
        catalogo.add(new Smartphone("Xiaomi", "13T", 2899.00, 6.67, 12, 256, 50));

        // Laptops
        catalogo.add(new Laptop("Dell", "Inspiron 15", 3499.00, "Intel i5-1235U", 8, 512, 15.6));
        catalogo.add(new Laptop("Apple", "MacBook Air M2", 9999.00, "Apple M2", 8, 256, 13.6));
        catalogo.add(new Laptop("Lenovo", "IdeaPad 3", 2799.00, "Intel i3-1215U", 8, 256, 15.6));
        catalogo.add(new Laptop("Asus", "VivoBook 14", 3199.00, "AMD Ryzen 5", 16, 512, 14.0));

        // TVs
        catalogo.add(new TV("Samsung", "QLED 55\"", 3999.00, 55, "4K", true));
        catalogo.add(new TV("LG", "OLED 48\"", 5499.00, 48, "4K", true));
        catalogo.add(new TV("TCL", "43\" Full HD", 1499.00, 43, "Full HD", true));
        catalogo.add(new TV("Philco", "32\" HD", 999.00, 32, "HD", false));

        return catalogo;
    }
}
