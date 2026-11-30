package com.zenith.module.impl;

import com.zenith.module.Category;
import com.zenith.module.Module;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import java.util.Set;

public class XRay extends Module {
    private static final Set<Block> VISIBLE = Set.of(
            Blocks.DIAMOND_ORE, Blocks.DEEPSLATE_DIAMOND_ORE,
            Blocks.IRON_ORE, Blocks.DEEPSLATE_IRON_ORE,
            Blocks.GOLD_ORE, Blocks.DEEPSLATE_GOLD_ORE,
            Blocks.EMERALD_ORE, Blocks.DEEPSLATE_EMERALD_ORE,
            Blocks.ANCIENT_DEBRIS, Blocks.NETHER_GOLD_ORE,
            Blocks.LAPIS_ORE, Blocks.DEEPSLATE_LAPIS_ORE,
            Blocks.REDSTONE_ORE, Blocks.DEEPSLATE_REDSTONE_ORE,
            Blocks.COPPER_ORE, Blocks.DEEPSLATE_COPPER_ORE,
            Blocks.COAL_ORE, Blocks.DEEPSLATE_COAL_ORE,
            Blocks.CHEST, Blocks.TRAPPED_CHEST, Blocks.SPAWNER
    );

    public XRay() { super("XRay", Category.RENDER); }
    public boolean isVisible(Block b) { return VISIBLE.contains(b); }
}
