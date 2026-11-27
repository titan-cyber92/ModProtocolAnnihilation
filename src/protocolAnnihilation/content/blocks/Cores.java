package protocolAnnihilation.content.blocks;

import mindustry.world.Block;
import protocolAnnihilation.classes.blocks.AdvancedCore;

public class Cores {
    public static Block CoreOutpost;
    public static void loadContent() {
        CoreOutpost = new AdvancedCore("core-outpost"){{
            size = 4;
            scaledHealth = 2250;
            armor = 10;
            itemCapacity = 2000;
            unitCapModifier = 5;
            powerProduction = 7.08333333f;
        }};
    }
}
