public class Burger extends FoodItem implements Discountable {

    private boolean hasCheese;

    public Burger(int id, String name, double price, boolean hasCheese) {
        super(id, name, price);
        this.hasCheese = hasCheese;
    }

    public boolean isHasCheese() {
        return hasCheese;
    }

    public void setHasCheese(boolean hasCheese) {
        this.hasCheese = hasCheese;
    }

    @Override
    public void prepare() {
        System.out.println(getName() + " burger is being prepared...");
    }

    @Override
    public double calculateDiscount() {
        return getPrice() * 0.05;
    }
}