package uk.ac.westminster.products_api;

// A PhysicalProduct IS-A Product: it has an id, name and price.
// A ShoppingCart is NOT a Product: it holds products (HAS-A).
public class PhysicalProduct extends Product{
    private double weightKg;
    private String dimensions;

    public PhysicalProduct(){

    }

    public PhysicalProduct(Long id, String name, double price, double weightKg, String dimensions){
        super(id, name,price);
        this.weightKg = weightKg;
        this.dimensions = dimensions;

    }

    public double getWeightKg(){
        return weightKg;
    }

    public String getDimensions() {
        return dimensions;
    }
}
