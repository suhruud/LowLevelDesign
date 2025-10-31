package Restaurant;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Catalogue  implements  Searcher{

    private final Map<String, MenuItem> items = new HashMap<>();

    public void addItem(MenuItem item) {
        items.put(item.name, item);
    }

    @Override
    public List<MenuItem> search(String keyword) {
        return List.of();
    }

    public MenuItem getItem(String id) {
        MenuItem item = items.get(id);
        if (item == null) {
            throw new IllegalArgumentException("Menu item with ID " + id + " not found.");
        }
        return item;
    }
}
