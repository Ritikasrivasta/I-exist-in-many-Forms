
class Wonder {
    void location() {
        System.out.println("Wonder location");
    }
}

class TajMahal extends Wonder {
    void location() {
        System.out.println("Taj Mahal Agra, India");
    }
}

class GreatWall extends Wonder {
    void location() {
        System.out.println("Great Wall China");
    }
}

class Petra extends Wonder {
    void location() {
        System.out.println("Petra Jordan");
    }
}

class Colosseum extends Wonder {
    void location() {
        System.out.println("Colosseum Rome, Italy");
    }
}

class ChichenItza extends Wonder {
    void location() {
        System.out.println("Chichen Itza Mexico");
    }
}

class MachuPicchu extends Wonder {
    void location() {
        System.out.println("Machu Picchu Peru");
    }
}

class ChristRedeemer extends Wonder {
    void location() {
        System.out.println("Christ the Redeemer Rio de Janeiro, Brazil");
    }
}

public class SevenWondersDemo {
    public static void main(String[] args) {

        Wonder w;

        w = new TajMahal();
        w.location();

        w = new GreatWall();
        w.location();

        w = new Petra();
        w.location();

        w = new Colosseum();
        w.location();

        w = new ChichenItza();
        w.location();

        w = new MachuPicchu();
        w.location();

        w = new ChristRedeemer();
        w.location();
    }
}
