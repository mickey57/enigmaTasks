package model;

import java.util.HashSet;
import java.util.Set;

abstract class Tree implements ITree{
    protected Trunk trunk;
    protected Set<Branch> branches;

    public Tree(Trunk trunk, Set<Branch> branches) {
        this.trunk = trunk;
        this.branches = new HashSet<>(branches);
    }

    public Trunk getTrunk() {
        return trunk;
    }

    public void setTrunk(Trunk trunk) {
        this.trunk = trunk;
    }

    public Set<Branch> getBranches() {
        return branches;
    }

    public void setBranches(Set<Branch> branches) {
        this.branches = branches;
    }

    @Override
    public String toString() {
        return "Tree{" +
                "trunk=" + trunk +
                ", branches=" + branches +
                '}';
    }
    
}
