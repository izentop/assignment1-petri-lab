public class PetriTests {
  private static int passed = 0, failed = 0;

  private static void check(String name, boolean condition) {
    if (condition) {
      passed++;
      System.out.println("PASS " + name);
    } else {
      failed++;
      System.out.println("FAIL " + name);
    }
  }

  public static void main(String[] args) {
    Microbe a = new Microbe("Bob", "E.coli", 90, 1.0);
    Microbe d = a.divide();
    check("divide halves parent energy", a.getEnergy() == 45);
    check("daughter has name and generation",
        d.getName().equals("Bob-g2") && d.getGeneration() == 2);

    Microbe b = new Microbe("B", "E.coli");
    b.eat(10);
    check("eat adds energy", b.getEnergy() == 60);
    check("metabolism of size 1.5 is 5", new Microbe("C", "E.coli", 50, 1.5).metabolism() == 5);

    b.eat(Integer.MAX_VALUE);
    check("energy is capped at 100", b.getEnergy() == 100);
    check("can divide at 80", new Microbe("D", "E.coli", 80, 1.0).canDivide());
    check("cannot divide at 79", !new Microbe("E", "E.coli", 79, 1.0).canDivide());

    Microbe zero = new Microbe("Z", "E.coli", 0, 1.0);
    check("energy 0 is alive before live", zero.isAlive());
    zero.live();
    check("energy 0 dies after live", !zero.isAlive() && zero.getEnergy() == 0);
    check("size 10.0 is valid", b.setSize(10.0));

    Microbe bad = new Microbe("  ", null, 500, -3);
    check("blank name and null species replaced",
        bad.getName().equals("microbe") && bad.getSpecies().equals("unknown"));
    check("bad energy and size replaced", bad.getEnergy() == 50 && bad.getSize() == 1.0);
    check("NaN size rejected", !bad.setSize(Double.NaN) && bad.getSize() == 1.0);
    check("dead microbe cannot eat", !zero.eat(10));
    check("negative food rejected", !bad.eat(-5) && bad.getEnergy() == 50);

    PetriDish dish = new PetriDish("", 500);
    check("bad label and capacity replaced",
        dish.getLabel().equals("dish") && dish.getCapacity() == 10);
    check("null is not added", !dish.add(null) && dish.getCount() == 0);

    dish.add(zero);
    dish.add(bad);
    check("removeDead keeps no gaps",
        dish.removeDead() == 1 && dish.get(0) == bad && dish.get(1) == null);

    PetriDish full = new PetriDish("full", 1);
    Microbe p = new Microbe("P", "E.coli", 100, 1.0);
    full.add(p);
    check("full dish loses daughter, parent still pays",
        full.tick() == 0 && full.getCount() == 1 && p.getEnergy() == 48);

    PetriDish s = new PetriDish("S", 5);
    s.add(new Microbe("L", "E.coli", 40, 1.0));
    s.add(new Microbe("H", "E.coli", 70, 1.0));
    check("strongest returns the highest energy", s.strongest().getName().equals("H"));
    check("averageEnergy is 55.0", s.averageEnergy() == 55.0);
    check("countAlive is 2", s.countAlive() == 2);
    check("empty dish has no strongest and average 0.0",
        new PetriDish("E", 3).strongest() == null
            && new PetriDish("E", 3).averageEnergy() == 0.0);

    System.out.println();
    System.out.println("passed: " + passed + ", failed: " + failed);
  }
}
