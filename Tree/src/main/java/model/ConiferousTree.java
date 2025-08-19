package model;

import java.util.Set;

public abstract class ConiferousTree extends Tree {

    public ConiferousTree(Trunk trunk, Set<Branch> branches) {
        super(trunk, branches);
    }

    @Override
    public void grow() {
        trunk.grow(0.1, 0.15);
        branches.forEach(b -> {b.grow(0.1, 0.1, 0.01, 10);});
        branches.add(new Branch(Set.of(new Leaf(0.05, 0.05)), 1.2));
    }
}
