public class Order {

    private int id;
    private Customer customer;
    private FoodItem[] items;
    private OrderStatus status;
    private int itemCount;

    public Order(int id, Customer customer) {
        this.id = id;
        this.customer = customer;
        this.items = new FoodItem[10];
        this.status = OrderStatus.NEW;
        this.itemCount = 0;
    }

    public void addItem(FoodItem item) {
        if (itemCount < items.length) {
            items[itemCount] = item;
            itemCount++;
        }
    }

    public void printOrder() {
        System.out.println("Order ID: " + id);
        System.out.println("Status: " + status);

        customer.printInfo();

        for (int i = 0; i < itemCount; i++) {
            items[i].printInfo();
        }
    }

    public void changeStatus(OrderStatus status) {
        this.status = status;
    }

    public void removeItem(int itemId) {
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getId() == itemId) {

                for (int j = i; j < itemCount - 1; j++) {
                    items[j] = items[j + 1];
                }

                items[itemCount - 1] = null;
                itemCount--;
                break;
            }
        }
    }

    public double calculateTotal() {
        double total = 0;

        for (int i = 0; i < itemCount; i++) {
            total += items[i].getPrice();
        }

        return total;
    }

    public double calculateTotalWithDiscount() {
        double total = 0;

        for (int i = 0; i < itemCount; i++) {
            total += items[i].getPrice();

            if (items[i] instanceof Discountable) {
                Discountable d = (Discountable) items[i];
                total -= d.calculateDiscount();
            }
        }

        return total;
    }

    public int getItemCount() {
        return itemCount;
    }

    public FoodItem findMostExpensiveItem() {
        if (itemCount == 0) {
            return null;
        }

        FoodItem mostExpensive = items[0];

        for (int i = 1; i < itemCount; i++) {
            if (items[i].getPrice() > mostExpensive.getPrice()) {
                mostExpensive = items[i];
            }
        }

        return mostExpensive;
    }

    public int getId() {
        return id;
    }

    public OrderStatus getStatus() {
        return status;
    }
}