package krill.heartflowers.item;

import krill.heartflowers.block.HeartFlowerBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Map;

public class HeartFlowerStemItem extends BlockItem {
    public HeartFlowerStemItem(Block block, Item.Properties props) {
        super(block, props);
    }

    @Override
    protected BlockState getPlacementState(BlockPlaceContext ctx) {
        BlockState state = super.getPlacementState(ctx);
        return state == null ? null : state.setValue(HeartFlowerBlock.BLOOMING, false);
    }

    @Override
    public void registerBlocks(Map<Block, Item> map, Item item) {
    }
    @Override
    public String getDescriptionId() {
        return getOrCreateDescriptionId();
    }
}
