class Car implements Movable {
    private String model;

    public Car(String model) {
        this.model = model;
    }

    @Override
    public void move() {
        System.out.println(model + " drives on the road.");
    }
}