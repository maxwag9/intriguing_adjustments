package maxwag9.intriguing_adjustments.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
public final class ModBlocks {

    private static final String MOD_ID = "intriguing_adjustments";

    private static final Identifier ID =
            Identifier.fromNamespaceAndPath(MOD_ID, "player_pressure_plate");

    private static final ResourceKey<Block> BLOCK_KEY =
            ResourceKey.create(Registries.BLOCK, ID);

    private static final ResourceKey<Item> ITEM_KEY =
            ResourceKey.create(Registries.ITEM, ID);

    public static final Block PLAYER_PRESSURE_PLATE = register();

    private static Block register() {
        Block block = new PlayerPressurePlateBlock(
                BlockSetType.STONE,
                BlockBehaviour.Properties.ofFullCopy(Blocks.LIGHT_WEIGHTED_PRESSURE_PLATE)
                        .explosionResistance(2.0F)
                        .setId(BLOCK_KEY)
        );

        Registry.register(BuiltInRegistries.BLOCK, BLOCK_KEY, block);

        Registry.register(
                BuiltInRegistries.ITEM,
                ITEM_KEY,
                new BlockItem(
                        block,
                        new Item.Properties()
                                .useBlockDescriptionPrefix()
                                .setId(ITEM_KEY)
                )
        );

        return block;
    }

    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.REDSTONE_BLOCKS)
                .register(entries -> entries.accept(PLAYER_PRESSURE_PLATE));
    }
}