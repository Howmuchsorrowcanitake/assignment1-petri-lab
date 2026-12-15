
public class Main {
    public static void main(String[] args) {

        PetriDish dish = new PetriDish("My First Petri Dish", 20);

        Microbe m1 = new Microbe("Danara-banana", "Bacteria", 100, 0.5);
        Microbe m2 = new Microbe("Mike", "Bacteria", 90, 1.0);
        Microbe m3 = new Microbe("Anna", "Yeast", 85, 1.0);
        Microbe m4 = new Microbe("Bob", "Yeast", 60, 2.0);
        Microbe m5 = new Microbe("Tiny", "Bacteria", 1, 10.0);

        // Invalid input example
        Microbe invalid = new Microbe("", "", -5, 20.0);

        System.out.println("Invalid microbe:");
        System.out.println(invalid);
        System.out.println();

        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);

        System.out.println("Initial population:");
        dish.printReport();

        for (int i = 1; i <= 8; i++) {
            System.out.println("TICK " + i);


            if (i == 1 || i == 4) {
                dish.feedAll(10);
            }

            int divisions = dish.tick();

            System.out.println("New microbes: " + divisions);
            dish.printReport();

            if (i == 4) {
                int removed = dish.removeDead();
                System.out.println("Dead microbes removed: " + removed);
            }

        }

        System.out.println("FINAL RESULTS");
        System.out.println(dish);

        System.out.println("Strongest microbe:");
        System.out.println(dish.strongest());

        System.out.println("Average energy: " + dish.averageEnergy());
    }
}
