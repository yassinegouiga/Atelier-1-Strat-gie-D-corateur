package Exercice1;
public class Main {
    public static void main(String[] args) {
        ContextePrix contextePrix = new ContextePrix(new ReductionAucune());
        System.out.println(contextePrix.calculerPrix(100));
        contextePrix.setStrategieReduction(new ReductionFix(10));
        System.out.println(contextePrix.calculerPrix(100));
        contextePrix.setStrategieReduction(new ReductionPourcentage(25));
        System.out.println(contextePrix.calculerPrix(100));
    }
}
