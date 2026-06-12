public class Pizza extends FoodItem implements Discountable {

    private String size;

    public Pizza(int id, String name, double price, String size) {
        super(id, name, price);
        this.size = size;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    @Override
    public void prepare() {
        System.out.println(getName() + " pizza is being prepared...");
    }

    @Override
    public double calculateDiscount() {
        return getPrice() * 0.10;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Size: " + size);
    }
}