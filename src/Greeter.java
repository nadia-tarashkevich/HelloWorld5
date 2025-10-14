public class Greeter {
    private final String name;

    public Greeter(String name) {
        this.name = name;
    }

    public String greet() {
        // Cross-reference: Greeter creates and uses Farewell
        Farewell farewell = new Farewell("world");
        return "Hello from " + name + "! " + farewell.partingFrom(this);
    }

    public String getName() {
        return name;
    }
}
