package protocolAnnihilation.content.blocks;

import mindustry.content.Items;
import mindustry.content.UnitTypes;
import mindustry.type.Category;
import mindustry.world.Block;
import mindustry.world.meta.BuildVisibility;
import protocolAnnihilation.classes.blocks.AdvancedCore;

import static mindustry.type.ItemStack.with;

public class Cores {
    public static Block CoreOutpost;
    public static void loadContent() {
        CoreOutpost = new AdvancedCore("core-outpost"){{
            requirements(Category.effect, BuildVisibility.coreZoneOnly, with(Items.copper, 1000, Items.lead, 800));
            alwaysUnlocked = true;

            isFirstTier = true;
            unitType = UnitTypes.alpha;
            size = 4;
            scaledHealth = 2250;
            armor = 10;
            itemCapacity = 2000;
            unitCapModifier = 8;
            powerProduction = 7.08333333f;
        }};
    }
}
