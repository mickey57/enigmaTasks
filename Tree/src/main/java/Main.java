import model.*;

import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Oak oak = new Oak(new Trunk(0.5, 5.0),
                Set.of(new Branch(
                        Set.of(new Leaf(0.05, 0.05)), 1.2)));

        Pine pine = new Pine(new Trunk(0.5, 5.0),
                Set.of(new Branch(
                        Set.of(new Leaf(0.05, 0.05)), 1.2)));

        System.out.println("Hello Enigma");
        for(int i = 0; i < 10; i++) {
            oak.grow();
            pine.grow();
        }

        System.out.println("Oak: " + oak + "\nPine: " + pine);

    }
}
