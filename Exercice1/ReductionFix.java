package Exercice1;
public class ReductionFix implements StrategieReduction {
    private double montant;
    public ReductionFix(double montant) {
        this.montant = montant;
    }
    @Override
    public double calculerReduction(double prix) {
        return prix - montant;
    }
}
