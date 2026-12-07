package au.net.bb248756.mods.on_the_plate.items;

import au.net.bb248756.mods.on_the_plate.blocks.ModBlocks;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import static au.net.bb248756.mods.on_the_plate.On_the_plate.MODID;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    public static final DeferredItem<BlockItem> EXAMPLE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("example_block", ModBlocks.EXAMPLE_BLOCK);

    public static final DeferredItem<Item> EXAMPLE_ITEM =
            ITEMS.registerSimpleItem("example_item", prop -> prop.food(
                    new FoodProperties.Builder().alwaysEdible().nutrition(1).saturationModifier(2f).build()));

    public static final DeferredItem<Item> COW_ITEM = ITEMS.registerSimpleItem("cow",prop -> prop);
    public static final DeferredItem<Item> PIG_ITEM = ITEMS.registerSimpleItem("pig",prop -> prop);
    public static final DeferredItem<Item> SHEEP_ITEM = ITEMS.registerSimpleItem("sheep",prop -> prop);

    public static void load(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
