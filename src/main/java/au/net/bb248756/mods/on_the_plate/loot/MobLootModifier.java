package au.net.bb248756.mods.on_the_plate.loot;

import au.net.bb248756.mods.on_the_plate.On_the_plate;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class MobLootModifier extends LootModifier {
    public static final MapCodec<MobLootModifier> CODEC =
            RecordCodecBuilder.mapCodec(inst ->
                    LootModifier.codecStart(inst)
                            .and(BuiltInRegistries.ITEM.byNameCodec()
                                    .fieldOf("item")
                                    .forGetter(mobLootModifier -> mobLootModifier.item))
                            .apply(inst, MobLootModifier::new)
            );

    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> GLOBAL_LOOT_MODIFIER_SERIALISERS =
            DeferredRegister.create(NeoForgeRegistries.GLOBAL_LOOT_MODIFIER_SERIALIZERS, On_the_plate.MODID);

    public static final Supplier<MapCodec<MobLootModifier>> MOB_LOOT_MODIFIER = GLOBAL_LOOT_MODIFIER_SERIALISERS.register("mob_loot_table_modifier", () -> MobLootModifier.CODEC);

    private final Item item;

    protected MobLootModifier(LootItemCondition[] conditionsIn, Item item) {
        super(conditionsIn);
        this.item = item;
    }

    public Item getItem() {
        return item;
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> loot, LootContext lootContext) {
        On_the_plate.LOGGER.info("MOB LOOT MODIFIER EXECUTED!");
        loot.clear();
        loot.add(item.getDefaultInstance());
        return loot;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }

    public static void load(IEventBus eventBus) {
        GLOBAL_LOOT_MODIFIER_SERIALISERS.register(eventBus);
        On_the_plate.LOGGER.info("MOB LOOT MODIFIER REGISTERED!");
    }
}
