/*
Bharat Valecha
2600240489-2
*/
public class Electronics extends Product{
    protected String brand;

    public Electronics(String category,String name, int id, double price,String brand,int productCount) {
        super(category,name, id, price,productCount);
        this.brand = brand;
    }
    public String getBrand() {
        return brand;
    }



    @Override
    public String getDescription(){
        return "Electronics " +" Product ID: " + getId() + " Product Name: " + getName() + " Price: " + getPrice() + " Available Quantities: " + getProductCount() + " Brand: " +  getBrand() ;
    }
}
