package equals;

class Product
{
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (obj == null)
            return false;

        if (getClass() != obj.getClass())
            return false;

        Product p = (Product) obj;

        // compare id, name, price
        return id == p.id && name.equals(p.name) && price == p.price;
            
     
    }
}

public class ProductDriver {

    public static void main(String[] args) {
        Product p = new Product(101, "hp", 5000);
        Product p1 = new Product(101, "lenovo", 5000);

        System.out.println(p.equals(p1));
    }
}
