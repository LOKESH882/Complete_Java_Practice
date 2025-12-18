package toString;

public class Product {
    int productId;
    String productName;
    double cost;

    public Product(int productId, String productName, double cost) {
        this.productId = productId;
        this.productName = productName;
        this.cost = cost;
    }

    @Override
    public String toString() {
        return "Product [productId=" + productId + ", productName=" + productName + ", cost=" + cost + "]";
    }

    public static void main(String[] args) {
        Product p1 = new Product(201, "Laptop", 75000.0);
        System.out.println(p1);
    }
}