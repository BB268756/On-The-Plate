package au.net.bb248756.mods.on_the_plate.items;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import static au.net.bb248756.mods.on_the_plate.On_the_plate.MODID;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> EXAMPLE_TAB =
            CREATIVE_MODE_TABS.register("example_tab",
                    () -> CreativeModeTab.builder().title(Component.translatable("itemGroup.on_the_plate"))
                            .withTabsBefore(CreativeModeTabs.COMBAT)
                            .icon(() -> ModItems.EXAMPLE_ITEM.get().getDefaultInstance())
                            .displayItems((parameters, output) -> {
        output.accept(ModItems.EXAMPLE_ITEM.get());

        output.accept(ModItems.COW_ITEM);
        output.accept(ModItems.PIG_ITEM);
        output.accept(ModItems.SHEEP_ITEM);
    }).build());

    public static void load(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
