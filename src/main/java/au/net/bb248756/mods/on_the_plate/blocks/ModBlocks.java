package au.net.bb248756.mods.on_the_plate.blocks;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import static au.net.bb248756.mods.on_the_plate.On_the_plate.MODID;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);

    public static final DeferredBlock<Block> EXAMPLE_BLOCK =
            BLOCKS.registerSimpleBlock("example_block", prop -> prop.mapColor(MapColor.STONE));

    public static void load(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
