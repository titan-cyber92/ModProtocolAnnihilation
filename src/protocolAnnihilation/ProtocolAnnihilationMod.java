package protocolAnnihilation;

import arc.*;
import arc.util.*;
import mindustry.Vars;
import mindustry.game.EventType.*;
import mindustry.mod.*;
import mindustry.ui.dialogs.*;
import protocolAnnihilation.content.ProtocolAnnihilationContent;

public class ProtocolAnnihilationMod extends Mod{

    public ProtocolAnnihilationMod(){
        Log.info("Loaded ExampleJavaMod constructor.");

        //listen for game load event
        Events.on(ClientLoadEvent.class, e -> {
            //show dialog upon startup
            Time.runTask(10f, () -> {
                BaseDialog dialog = new BaseDialog("frog");
                dialog.cont.add("behold").row();
                dialog.cont.image(Core.atlas.find("mod-protocol-annihilation-frog")).pad(20f).row();
                dialog.cont.button("I see", dialog::hide).size(100f, 50f);
                dialog.show();
            });
        });
    }

    @Override
    public void loadContent(){
        var mod = Vars.mods.locateMod("mod-protocol-annihilation");

        mod.meta.description = String.join("", mod.meta.description, "\n\n", "@mod-protocol-annihilation.description");

        ProtocolAnnihilationContent.loadContent();
    }

}
