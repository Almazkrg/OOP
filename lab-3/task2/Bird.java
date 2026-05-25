class Bird implements Flyable {
    private String name;

    public Bird(String name) {
        this.name = name;
    }

    @Override
    public void move() {
        System.out.println(name + " moves by flying in the air.");
    }

    @Override
    public void fly() {
        System.out.println(name + " is flying.");
    }
}