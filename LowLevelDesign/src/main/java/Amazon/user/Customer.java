package Amazon.user;

import Amazon.Cart;
import Amazon.product.Product;

public abstract class Customer {
    Cart cart;

    public void addToCart(Product product, int qty) {
    }

    public Cart getCart() {
        return cart;
    }
}
