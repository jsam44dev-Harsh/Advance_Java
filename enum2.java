enum Laptop {
    MacBook(2000), Surface(800), ThinkPad(1000), XPS(1500);

    Laptop() {
        price = 500;
    }

    private int price;

    Laptop(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}

public class enum2 {
    public static void main(String[] args) {
        Laptop lap = Laptop.MacBook;
        System.out.println(lap);

        for (Laptop L : Laptop.values()) {
            System.out.println(L + " : " + L.getPrice());
        }
    }
}
