class Car implements Moveable {
    private String model;

    public Car(String model) {
        this.model = model;
    }

    @Override
    public void move() {
        System.out.println(model + " moves on the road.");
    }
}