
abstract class Figure {
    abstract void area(); 
}

class Rectangle extends Figure {
    void area() {
        int l = 5, b = 4;
        System.out.println("Area of Rectangle: " + (l * b));
    }
}

class Circle extends Figure {
    void area() {
        int r = 3;
        System.out.println("Area of Circle: " + (3.14 * r * r));
    }
}

public class AbstractionFigure {
    public static void main(String[] args) {

        Figure f;

        f = new Rectangle();
        f.area();

        f = new Circle();
        f.area();
    }
}
