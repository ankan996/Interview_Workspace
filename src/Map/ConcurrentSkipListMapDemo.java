package Map;

import java.util.concurrent.ConcurrentSkipListMap;
import java.util.logging.Logger;

public class ConcurrentSkipListMapDemo {
    private static final Logger logger = Logger.getLogger(ConcurrentSkipListMap.class.getName());
    public static void main(String[] args) {
        ConcurrentSkipListMap<String, Integer> map = new ConcurrentSkipListMap<>();
        map.put("Apple", 2);
        logger.info(() -> "Concurrent skip list map contents - " + map);
        System.out.println(map);
    }
}
