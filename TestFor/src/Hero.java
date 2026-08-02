public abstract class Hero implements Attacker {
    protected String name;

    public Hero(String name) {
        this.name = name;
    }
    public abstract void attack();

    public void heal() {
        System.out.println("[Hero] 10 recovered");
    }
}
