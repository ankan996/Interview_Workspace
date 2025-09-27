package Map;

import java.util.EnumMap;
import java.util.Map;
import java.util.logging.Logger;

public class EnumMapDemo {
    private static final Logger logger = Logger.getLogger(EnumMapDemo.class.getName());
    public static void main(String[] args) {

        Map<Day, String> enumMap = new EnumMap<>(Day.class);
        enumMap.put(Day.TUESDAY, "Gym");
        enumMap.put(Day.MONDAY, "Walk");
        logger.info(() -> "EnumMap contents: " + enumMap);
        System.out.println(enumMap);

        String s = enumMap.get(Day.TUESDAY);
        System.out.println(s);
    }
}

 // to store any constant values we use enum in java

enum Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}
