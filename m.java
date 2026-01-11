class HillStation {
    void location() {
        System.out.println("Hill Station Location");
    }

    void famousFor() {
        System.out.println("Famous for its beauty");
    }
}

class Ooty extends HillStation {
    void location() {
        System.out.println("Ooty is in Tamil Nadu");
    }

    void famousFor() {
        System.out.println("Famous for tea gardens");
    }
}

class Shimla extends HillStation {
    void location() {
        System.out.println("Shimla is in Himachal Pradesh");
    }

    void famousFor() {
        System.out.println("Famous for colonial architecture");
    }
}

class Darjeeling extends HillStation {
    void location() {
        System.out.println("Darjeeling is in West Bengal");
    }

    void famousFor() {
        System.out.println("Famous for tea and Kanchenjunga view");
    }
}

public class HillStationDemo {
    public static void main(String[] args) {

        HillStation h;

        h = new Ooty();
        h.location();
        h.famousFor();

        System.out.println();

        h = new Shimla();
        h.location();
        h.famousFor();

        System.out.println();

        h = new Darjeeling();
        h.location();
        h.famousFor();
    }
}
