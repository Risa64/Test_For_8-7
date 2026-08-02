public abstract class Hero implements Attacker {
    protected String name;

    public Hero(String name) {
        this.name = name;
        System.out.println("[Hero] name" + this.name);
    }
    public abstract void attack();

    public void heal() {
        System.out.println("[Hero]10 recovered");
    }
}
