// Task 6
public class Main {
    public static void main(String[] args) {
        // TODO Task 6:
        //  1. Create 3 products:
        //       new Product("P001", "Notebook", 59.5, 20, "Stationery")
        //       new Product("P002", "Pen", 15.0)
        //       new Product("P003", "Bag", 250.0, 3, "Bags")
        Product p1 = new Product("P001", "Notebook", 59.5, 20, "Stationery");
        Product p2 = new Product("P002", "Pen", 15.0);
        Product p3 = new Product("P003", "Bag", 250.0, 3, "Bags");


        //  2. Print these 6 lines. Use the CLASS NAME for static members,
        //     for example Product.getTotalProducts() and PriceUtil.toBaht(...)
        //       Products created: 3
        System.out.println("Products created: " + Product.getTotalProducts());
        //       P003 id: 3
        System.out.println(p3.code + " id: " + p3.id);
        //       Pen with VAT: 16.05 THB
        System.out.println(p2.name + " with VAT: " + PriceUtil.toBaht(PriceUtil.withVat(p2.price)));
        //       Bag low stock: true
        System.out.println(p3.name + " low stock: " + p3.isLowStock());
        //       Bag 20% off: 200.00 THB
        System.out.println(p3.name + " 20% off: " + PriceUtil.toBaht(PriceUtil.applyDiscount(p3.price, 20)));
        //       Cheaper: Pen
        System.out.println("Cheaper: " + Product.cheaper(p1, p2).name);
    }
}