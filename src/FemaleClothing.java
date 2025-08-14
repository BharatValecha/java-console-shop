/*
Bharat Valecha
2600240489-2
*/
public class FemaleClothing extends Clothing{
    private String design;


    public FemaleClothing(String category,String name, int id, double price, String brand, String size, String design, int productCount) {
        super(category,name, id, price, brand, size, productCount);
        this.design =design;
    }

    public String getDesign() {
        return design;
    }

    @Override
    public String getDescription() {
        return "Female Clothing " +" Product ID: " + getId() + " Product Name: " + getName() + " Price: " + getPrice() + " Available Quantities: " + getProductCount() + " Size: " + getSize() + " Brand: " +  getBrand() + " Pattern: " + getDesign();
    }
}
