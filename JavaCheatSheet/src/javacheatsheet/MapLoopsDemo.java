package javacheatsheet;

import java.time.LocalDate;
import java.util.Map;
import java.util.TreeMap;

public class MapLoopsDemo {

    // A Map stores pairs: a KEY and a VALUE. You use the key to find the value.
    // A for-each loop can't loop over a Map itself:
    //     for (Car c : garage) { }   // ERROR: Can only iterate over an array
    //                                //        or an instance of java.lang.Iterable
    // Fix: ask the map for ONE SIDE of itself, then loop over that.
    //     garage.values()   -> just the objects        (loop variable: Car)
    //     garage.keySet()   -> just the keys           (loop variable: String)
    //     garage.entrySet() -> key and value as pairs  (loop variable: Map.Entry<String, Car>)
    // RULE: the type before the colon must match what comes after it.

    // simple class just for the examples
    static class Car {
        private String colour;
        private LocalDate soldDate; // null = not sold yet

        Car(String colour, LocalDate soldDate) {
            this.colour = colour;
            this.soldDate = soldDate;
        }

        public String getColour() { return colour; }
        public LocalDate getSoldDate() { return soldDate; }
    }

    // builds the test map used by every example
    private static TreeMap<String, Car> makeGarage() {
        TreeMap<String, Car> garage = new TreeMap<>();
        // put(key, value)
        garage.put("C001", new Car("red", LocalDate.of(2026, 10, 1))); // red, sold
        garage.put("C002", new Car("blue", null));                     // blue, not sold
        garage.put("C003", new Car("red", null));                      // red, not sold
        return garage;
    }

    public static void loopValues() {
        // values(): loops over the OBJECTS. The one you'll use most.
        // c IS one whole Car each time round, so just call its getters
        // no need to return or fetch it
        TreeMap<String, Car> garage = makeGarage();
        for (Car c : garage.values()) {
            System.out.println("values: " + c.getColour());
        }
        // prints red, blue, red
    }

    public static void loopKeys() {
        // keySet(): loops over the KEYS only
        // need the object too? use garage.get(id)
        TreeMap<String, Car> garage = makeGarage();
        for (String id : garage.keySet()) {
            System.out.println("keySet: " + id);
        }
        // prints C001, C002, C003 (TreeMap keeps keys in order)
    }

    public static void loopBoth() {
        // entrySet(): loops over KEY and VALUE together as pairs
        // getKey() gives the key, getValue() gives the object
        TreeMap<String, Car> garage = makeGarage();
        for (Map.Entry<String, Car> e : garage.entrySet()) {
            System.out.println("entrySet: " + e.getKey() + " " + e.getValue().getColour());
        }
        // prints C001 red, C002 blue, C003 red
    }

    public static boolean hasUnsoldRed() {
        // PATTERN: "is there one that matches?" gives a yes or no answer
        // returns boolean, not void, because the caller wants an answer
        // BOTH conditions go in one if, joined with &&
        // Strings: use .equals(), not ==    No date: use == null
        TreeMap<String, Car> garage = makeGarage();
        for (Car c : garage.values()) {
            if (c.getColour().equals("red") && c.getSoldDate() == null) {
                return true; // found one, stop now (INSIDE the loop)
            }
            // no match: carry on to the next car
        }
        return false; // checked them ALL, none matched (AFTER the loop)
        // returns true here because of C003
    }

    // COMMON MISTAKES
    // return false INSIDE the loop: stops at the first car that doesn't match,
    //     so the answer is often wrong
    // no return false at the end: "This method must return a result of type boolean"
    // output like Car@448139f0: printing an object with no toString(),
    //     print its getters instead or add a toString() to the class

}
