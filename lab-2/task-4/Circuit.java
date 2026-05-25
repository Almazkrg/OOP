public abstract class Circuit {
    public abstract double getResistance();
    public abstract double getPotentialDiff();
    public abstract void applyPotentialDiff(double V);

    public double getPower() {
        double v = getPotentialDiff();
        double r = getResistance();
        return (v * v) / r;
    }

    public double getCurrent() {
        double v = getPotentialDiff();
        double r = getResistance();
        return v / r;
    }
}