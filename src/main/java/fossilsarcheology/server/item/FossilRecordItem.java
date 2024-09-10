package fossilsarcheology.server.item;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.JukeboxSong;

public class FossilRecordItem extends Item implements DefaultRenderedItem {

    public final String recordName;


    public FossilRecordItem(String string, ResourceKey<JukeboxSong> sound, String name) {
        super(new Properties()
            .stacksTo(1)
            .jukeboxPlayable(sound)
        );
        this.recordName = string;
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.ITEMS);
        FAItemRegistry.setItemId(this, name);

    }
}