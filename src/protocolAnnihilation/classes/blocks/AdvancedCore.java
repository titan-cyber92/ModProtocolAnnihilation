package protocolAnnihilation.classes.blocks;

import mindustry.world.blocks.storage.CoreBlock;
import mindustry.world.meta.Stat;
import mindustry.world.meta.StatUnit;

public class AdvancedCore extends CoreBlock {
    public float powerProduction;

    public AdvancedCore(String name) {
        super(name);
        consumesPower = false;
        outputsPower = true;
    }

    public float getDisplayedPowerProduction(){
        return powerProduction;
    }

    @Override
    public void setStats(){
        super.setStats();
        stats.add(Stat.basePowerGeneration, powerProduction * 60.0f, StatUnit.powerSecond);
    }

    public class AdvancedCoreBuild extends CoreBuild {
        @Override
        public float getPowerProduction(){
            return powerProduction;
        }
    }
}
