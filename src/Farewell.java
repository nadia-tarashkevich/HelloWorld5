public class Farewell {
    private final String audience;

    public Farewell(String audience) {
        this.audience = audience;
    }

    // Cross-reference back to Greeter via method parameter
    public String partingFrom(Greeter greeter) {
        return "Goodbye, " + audience + " — from " + greeter.getName() + ".";
    }

    public String getAudience() {
        return audience;
    }
}
