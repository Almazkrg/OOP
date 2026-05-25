class Airplane implements Flyable {
    private String model;

    public Airplane(String model) {
        this.model = model;
    }

    @Override
    public void move() {
        System.out.println(model + " moves through the sky.");
    }

    @Override
    public void fly() {
        System.out.println(model + " is flying at high altitude.");
    }
}