package Restaurant;

public class MenuItem {
    String name;
    String description;
    double price;

    public MenuItem(String name, String description, double price){
        this.name = name;
        this.description = description;
        this.price = price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isAvailable(){
        return true;
    }
}
