/*
Bharat Valecha
2600240489-2
*/
public abstract class Clothing extends Product{
    protected String brand;
    protected String size;

    public Clothing(String category,String name, int id, double price, String brand, String size, int productCount) {
        super(category,name, id, price,productCount);
        this.brand = brand;
        this.size = size;
    }
    public String getBrand() {
        return brand;
    }

    public String getSize() {
        return size;
    }


    @Override
    public abstract String getDescription();

}
