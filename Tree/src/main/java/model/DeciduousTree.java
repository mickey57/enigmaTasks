package model;

import java.util.Set;

public class DeciduousTree extends Tree {

    public DeciduousTree(Trunk trunk, Set<Branch> branches) {
        super(trunk, branches);
    }

    @Override
    public void grow() {
        trunk.grow(0.15, 0.2);
        branches.forEach(b -> {b.grow(0.1, 0.1, 0.1, 3);});
        branches.add(new Branch(Set.of(new Leaf(0.05, 0.05)), 1.2));
        branches.add(new Branch(Set.of(new Leaf(0.05, 0.05)), 1.2));
    }
}
