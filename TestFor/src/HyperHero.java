public final class HyperHero extends Hero {
    public HyperHero(String name) {
        super(name);
    }
    public void attack() {
        System.out.println("[Hyper] Give damage 30");
    }
    public void heal() {
        System.out.println("[Hyper] 20 Recovered");
    }
}
