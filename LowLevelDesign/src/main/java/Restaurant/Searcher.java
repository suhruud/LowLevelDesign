package Restaurant;

import java.util.List;

public interface Searcher {
    List<MenuItem> search(String keyword);
}
