package com.epherical.croptopia.client;

import com.epherical.croptopia.register.helpers.TreeCrop;
import net.minecraft.client.color.block.BlockColor;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.FoliageColor;
import net.minecraft.world.level.block.Block;

import java.util.function.Consumer;

import static com.epherical.croptopia.CroptopiaCommon.cropBlocks;
import static com.epherical.croptopia.CroptopiaCommon.leafBlocks;

public class ClientFunctions {

    public BlockColor registerLeafColors() {
        return (state, level, pos, tintIndex) -> level != null && pos != null
                ? BiomeColors.getAverageFoliageColor(level, pos)
                : FoliageColor.FOLIAGE_DEFAULT;
    }

    public Block[] leaves() {
        return leafBlocks.toArray(Block[]::new);
    }

    public Item[] items() {
        return TreeCrop.TREE_CROPS.stream().map(TreeCrop::getLeavesItem).toArray(Item[]::new);
    }

    public void registerBlockLayers(Consumer<Block> blockConsumer) {
        cropBlocks.forEach(blockConsumer);
    }
}
