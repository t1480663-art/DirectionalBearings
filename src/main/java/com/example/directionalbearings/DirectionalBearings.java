package com.example.directionalbearings;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;

@Mod(DirectionalBearings.MOD_ID)
public final class DirectionalBearings {
    public static final String MOD_ID = "directionalbearings";

    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(MOD_ID);

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(MOD_ID);

    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);

    public static final DeferredBlock<Block> DIRECTIONAL_BEARING =
            BLOCKS.registerSimpleBlock(
                    "directional_bearing",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.METAL)
                            .strength(3.5F, 6.0F)
            );

    public static final DeferredItem<BlockItem> DIRECTIONAL_BEARING_ITEM =
            ITEMS.registerSimpleBlockItem("directional_bearing", DIRECTIONAL_BEARING);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CREATIVE_TAB =
            CREATIVE_TABS.register("main", () ->
                    CreativeModeTab.builder()
                            .title(Component.translatable("itemGroup.directionalbearings"))
                            .icon(() -> new ItemStack(DIRECTIONAL_BEARING_ITEM.get()))
                            .displayItems((parameters, output) ->
                                    output.accept(DIRECTIONAL_BEARING_ITEM.get()))
                            .build()
            );

    public DirectionalBearings(IEventBus modBus) {
        BLOCKS.register(modBus);
        ITEMS.register(modBus);
        CREATIVE_TABS.register(modBus);
    }
}

