/*
Bharat Valecha
2600240489-2
*/
public class MaleClothing extends Clothing{
    private String material;

    public MaleClothing(String category,String name, int id, double price, String brand, String size, String material, int productCount) {
        super(category,name, id, price, brand, size,productCount);
        this.material = material;
    }

    public String getMaterial() {
        return material;
    }

    @Override
    public String getDescription() {
        return "Male Clothing" +" Product ID: " + getId() + " Product Name: " + getName() + " Price: " + getPrice() + " Available Quantities: " + getProductCount() + " Size: "+ getSize() + " Brand: " + getBrand() +" Material: " + getMaterial();
    }
}
