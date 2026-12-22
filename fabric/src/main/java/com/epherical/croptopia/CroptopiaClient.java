package com.epherical.croptopia;

import com.epherical.croptopia.client.ClientFunctions;
import com.epherical.croptopia.common.MiscNames;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.CropBlock;

public class CroptopiaClient implements ClientModInitializer {
    private static final ClientFunctions FUNCTIONS = new ClientFunctions();

    @Override
    public void onInitializeClient() {
        ColorProviderRegistry.BLOCK.register(FUNCTIONS.registerLeafColors(), FUNCTIONS.leaves());

        BuiltInRegistries.BLOCK.entrySet().stream()
                .filter(entry -> entry.getKey().identifier().getNamespace().equals(MiscNames.MOD_ID))
                .map(java.util.Map.Entry::getValue)
                .filter(block -> block instanceof CropBlock || block instanceof SaplingBlock || block instanceof LeavesBlock)
                .forEach(block -> BlockRenderLayerMap.putBlock(block, ChunkSectionLayer.CUTOUT));
    }
}
