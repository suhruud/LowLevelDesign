package Amazon.product;

import java.util.List;

public interface Search {
    public List<Product> searchByCategory(ProductCategory category);

    public List<Product> searchByName(String query);

}
