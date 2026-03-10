package Exercice1;
public class ContextePrix {
    private StrategieReduction strategieReduction;
    public ContextePrix(StrategieReduction strategieReduction) {
        this.strategieReduction = strategieReduction;
    }
    public void setStrategieReduction(StrategieReduction strategieReduction) {
        this.strategieReduction = strategieReduction;
    }
    public double calculerPrix(double prix) {
        return strategieReduction.calculerReduction(prix);
    }
}
