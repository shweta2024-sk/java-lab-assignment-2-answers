package LabAssignment2;

interface Operation {
    double PI = 3.142;
    void area();
    void volume();
}

class Circle implements Operation {
    double radius;

    Circle(double r) {
        radius = r;
    }

    public void area() {
        System.out.println("Circle Area: " + (PI * radius * radius));
    }

    public void volume() {
        System.out.println("Circle Volume: Not applicable");
    }
}

class Cylinder implements Operation {
    double radius, height;

    Cylinder(double r, double h) {
        radius = r;
        height = h;
    }

    public void area() {
        System.out.println("Cylinder Surface Area: " + (2 * PI * radius * (height + radius)));
    }

    public void volume() {
        System.out.println("Cylinder Volume: " + (PI * radius * radius * height));
    }
}

public class InterfaceDemo {
    public static void main(String[] args) {
        Circle c = new Circle(5);
        Cylinder cy = new Cylinder(3, 7);

        System.out.println("=== Circle ===");
        c.area();
        c.volume();

        System.out.println("\n=== Cylinder ===");
        cy.area();
        cy.volume();
    }
}
