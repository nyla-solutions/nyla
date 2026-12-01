package nyla.solutions.core.util.text;

import java.util.concurrent.ThreadLocalRandom;

public class TextRandomizer {
    public String pick(String... items) {
        if (items == null || items.length == 0) {
            return null;
        }
        int randomIndex = ThreadLocalRandom.current().nextInt(items.length);
        return items[randomIndex];
    }
}
