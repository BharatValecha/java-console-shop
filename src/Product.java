/*
Bharat Valecha
2600240489-2
*/
public abstract class Product {

    protected String name;
    protected double price;
    protected int id;
    protected int productCount;
    protected String category;

    public Product(String category,String name,int id, double price,int productCount) {
        this.category=category;
        this.name = name;
        this.id = id;
        this.price = price;
        this.productCount =productCount;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getId() {
        return id;
    }

    public int getProductCount() {
        return productCount;
    }

    public String getCategory() {
        return category;
    }

    public abstract String getDescription();

}
