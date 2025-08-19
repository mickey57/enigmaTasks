package model;

public class Trunk {
    private double radius;
    private double height;

    public Trunk(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public void grow(double incRad, double incHeight) {
        this.radius += incRad*this.radius;
        this.height += incHeight*this.radius;
    }

    @Override
    public String toString() {
        return "Trunk{" +
                "radius=" + radius +
                ", height=" + height +
                '}';
    }
}
