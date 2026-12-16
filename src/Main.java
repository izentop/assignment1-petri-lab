public class Main {
  public static void main(String[] args) {
    // test Main
    Microbe a = new Microbe("A", "E.coli", 500, -3);
    System.out.println(a.getName() + " " + a.getSpecies() + " "
            + a.getEnergy() + " " + a.getSize());

    Microbe b = new Microbe("B", "Yeast");
    System.out.println(b.getName() + " " + b.getEnergy() + " " + b.getSize());

    System.out.println(b.setName("   "));
    System.out.println(b.setSize(Double.NaN));
    System.out.println(b.setSize(2.5) + " " + b.getSize());
  }
}