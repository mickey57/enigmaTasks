package model;

public class Leaf {
    private double length;
    private double width;

    public Leaf(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public void grow(double incLen, double incWidth) {
        this.length += incLen * this.length;
        this.width += incWidth * this.width;
    }

    @Override
    public String toString() {
        return "Leaf{" +
                "length=" + length +
                ", width=" + width +
                '}';
    }
}
