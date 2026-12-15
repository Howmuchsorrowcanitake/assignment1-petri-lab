
public class PetriTests {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {

        // Normal cases
        Microbe a = new Microbe("A", "Bacteria", 50, 1.0);
        check("Microbe starts alive", a.isAlive());

        a.eat(20);
        check("Eating increases energy", a.getEnergy() == 70);

        Microbe b = new Microbe("B", "Yeast", 80, 1.0);
        Microbe daughter = b.divide();
        check("Microbe divides", daughter != null);
        check("Parent energy after division", b.getEnergy() == 40);
        check("Daughter energy after division", daughter.getEnergy() == 40);

        // Boundary cases
        Microbe c = new Microbe("C", "Bacteria", 95, 1.0);
        c.eat(20);
        check("Energy does not exceed 100", c.getEnergy() == 100);

        Microbe d = new Microbe("D", "Yeast", 50, 1.0);
        check("Minimum size is accepted", d.setSize(0.5));

        Microbe e = new Microbe("E", "Bacteria", 50, 1.0);
        check("Maximum size is accepted", e.setSize(10.0));

        // Invalid cases
        Microbe f = new Microbe("", "", -5, 20.0);
        check("Invalid name gets default", f.getName().equals("microbe"));
        check("Invalid species gets default", f.getSpecies().equals("unknown"));
        check("Invalid energy gets default", f.getEnergy() == 50);
        check("Invalid size gets default", f.getSize() == 1.0);

        check("Blank name cannot be set", !f.setName("   "));
        check("Invalid size cannot be set", !f.setSize(Double.NaN));

        // PetriDish tests
        PetriDish dish = new PetriDish("Test Dish", 5);

        check("Empty dish has zero count", dish.getCount() == 0);
        check("Microbe can be added", dish.add(a));
        check("Dish count increases", dish.getCount() == 1);
        check("Get returns stored microbe", dish.get(0) == a);
        check("Invalid index returns null", dish.get(5) == null);

        Microbe strong = new Microbe("Strong", "Bacteria", 100, 0.5);
        PetriDish divisionDish = new PetriDish("Division Test", 5);
        divisionDish.add(strong);

        check("Tick creates a daughter", divisionDish.tick() == 1);
        check("Daughter is added to dish", divisionDish.getCount() == 2);

        Microbe weak = new Microbe("Weak", "Yeast", 1, 10.0);
        PetriDish removalDish = new PetriDish("Removal Test", 5);
        removalDish.add(weak);
        removalDish.tick();

        check("Dead microbe is removed", removalDish.removeDead() == 1);
        check("Dish becomes empty after removal", removalDish.getCount() == 0);

        System.out.println();
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}