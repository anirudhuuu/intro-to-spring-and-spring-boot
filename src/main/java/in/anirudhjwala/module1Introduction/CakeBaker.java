package in.anirudhjwala.module1Introduction;

import in.anirudhjwala.module1Introduction.interfaces.Frosting;
import in.anirudhjwala.module1Introduction.interfaces.Syrup;

public class CakeBaker {
    private Frosting frosting;
    private Syrup syrup;

    public CakeBaker(Frosting frosting, Syrup syrup) {
        this.frosting = frosting;
        this.syrup = syrup;
    }

    void bakeCake() {
        System.out.println("Baking Cake with " + this.frosting.getFrostingType() + " and " + this.syrup.getSyrupType());
    }
}
