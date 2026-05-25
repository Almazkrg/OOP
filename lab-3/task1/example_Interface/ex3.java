class Robot implements Movable {
    private String id;

    public Robot(String id) {
        this.id = id;
    }

    @Override
    public void move() {
        System.out.println("Robot " + id + " walks using its mechanical legs.");
    }
}