package Exercice1;
public class ReductionPourcentage implements StrategieReduction {
    private double pourcentage;
    public ReductionPourcentage(double pourcentage) {
        this.pourcentage = pourcentage;
    }
    @Override
    public double calculerReduction(double prix) {
        return prix - (prix * (pourcentage / 100));
    }
}
