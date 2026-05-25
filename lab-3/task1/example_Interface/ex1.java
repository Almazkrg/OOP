class Bird implements Movable {
    private String name;
    public Bird(String name) {
        this.name = name;
    }
    @Override
    public void move() {
        System.out.println(name + " flies in the sky.");
    }
}