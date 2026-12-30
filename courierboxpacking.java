import java.util.ArrayList;
import java.util.Scanner;

public class courierboxpacking {
    private BoxManager manager = new BoxManager();

    void test(String name, int weight) {
        try {
            manager.pack(new Item(name, weight));
        } catch (InvalidWeightException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        courierboxpacking m = new courierboxpacking();

        while (true) {
            System.out.print("Enter item name: ");
            String name = sc.nextLine();

            if (name.equalsIgnoreCase("exit")) {
                break;
            }

            System.out.print("Enter item size: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid size");
                sc.nextLine();
                continue;
            }

            int weight = sc.nextInt();
            sc.nextLine();

            m.test(name, weight);
        }

        m.manager.display();
        sc.close();
    }
}

class InvalidWeightException extends Exception {
    InvalidWeightException(String msg) {
        super(msg);
    }
}

class Item {
    private String name;
    private int weight;

    Item(String name, int weight) {
        this.name = name;
        this.weight = weight;
    }

    String getName() {
        return name;
    }

    int getWeight() {
        return weight;
    }
}

class Box {
    private String size;
    private int capacity;
    private ArrayList<String> items = new ArrayList<>();

    Box(String size, int capacity) {
        this.size = size;
        this.capacity = capacity;
    }

    boolean add(Item item) {
        if (item.getWeight() <= capacity) {
            items.add(item.getName());
            capacity -= item.getWeight();
            return true;
        }
        return false;
    }

    void display() {
        System.out.println(size + " Box: " + items);
    }
}

interface Packing {
    void pack(Item item) throws InvalidWeightException;
}

class BoxManager implements Packing {
    private Box[] boxes = {
        new Box("Small", 5),
        new Box("Medium", 10),
        new Box("Large", 20)
    };

    public void pack(Item item) throws InvalidWeightException {
        if (item.getWeight() <= 0) {
            throw new InvalidWeightException("Invalid weight");
        }

        for (Box box : boxes) {
            if (box.add(item)) {
                return;
            }
        }

        throw new InvalidWeightException("No space available");
    }

    void display() {
        for (Box box : boxes) {
            box.display();
        }
    }
}