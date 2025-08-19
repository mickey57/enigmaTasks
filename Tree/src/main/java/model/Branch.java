package model;

import java.util.HashSet;
import java.util.Set;

public class Branch {
    private Set<Leaf> leaves;
    private double length;

    public Branch(Set<Leaf> leaves, double length) {
        this.leaves = new HashSet<>(leaves);
        this.length = length;
    }

    public Set<Leaf> getLeaves() {
        return leaves;
    }

    public void setLeaves(Set<Leaf> leaves) {
        this.leaves = leaves;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public void grow(double incLen, double incLfLen, double incLfWidth, int newLeaves) {
        this.length += incLen*this.length;
        leaves.forEach( l -> l.grow(incLen, incLfWidth));
        for(int i=0; i< newLeaves; i++)
            leaves.add(new Leaf(1.0, 1.0));
    }

    @Override
    public String toString() {
        return "Branch{" +
                "leaves=" + leaves +
                ", length=" + length +
                '}';
    }
}
