public class Main {
  public static void main(String[] args) {
    PetriDish dish = new PetriDish("Dish A", 12);

    dish.add(new Microbe("Abu", "E.coli", 85, 1.0));
    dish.add(new Microbe("Yagami Light", "E.coli", 90, 1.5));
    dish.add(new Microbe("Kira", "B.subtilis", 60, 0.5));
    dish.add(new Microbe("L", "B.subtilis", 30, 8.0));
    dish.add(new Microbe("Ryuk", "E.coli", 100, 10));

    Microbe invalid = new Microbe("", "E.coli", 500, -3);
    System.out.println("Invalid input -> " + invalid);
    dish.add(invalid);

    dish.printReport();

    for (int i = 1; i <= 10; i++) {
      System.out.println();
      if (i <= 4) {
        dish.feedAll(10);
      }
      int born = dish.tick();
      dish.printReport();
      int removed = dish.removeDead();
      System.out.println("Born: " + born + ", removed dead: " + removed);
    }

    System.out.println();
    System.out.println(dish);
    Microbe best = dish.strongest();
    System.out.println("Strongest: " + (best != null ? best : "none"));
    System.out.println("Average energy: " + String.format("%.1f", dish.averageEnergy()));
  }
}