//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        double springCost = 120.00;
        double summerCost = 85.50;
        double fallCost = 140.25;
        double winterCost = 200.75;
        double total = springCost + summerCost + fallCost + winterCost;

        System.out.println("Spring: $" + String.format("%.2f", springCost));
        System.out.println("Summer: $" + String.format("%.2f", summerCost));
        System.out.println("Fall:   $" + String.format("%.2f", fallCost));
        System.out.println("Winter: $" + String.format("%.2f", winterCost));
        System.out.println("Total yearly maintenance: $" + String.format("%.2f", total));
    }
}
