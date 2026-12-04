package krill.heartflowers.block;

import krill.heartflowers.Heartflowers;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.Vec3;

public class HeartFlowerBlock extends FlowerBlock {
    public static final BooleanProperty BLOOMING = BooleanProperty.create("blooming");
    public HeartFlowerBlock() {
        super(MobEffects.REGENERATION, 2400, BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY));
        registerDefaultState(
                getStateDefinition().any().setValue(BLOOMING, true)
        );
    }

    @Override
    public void entityInside(BlockState p_60495_, Level p_60496_, BlockPos p_60497_, Entity p_60498_) {
        if (!p_60495_.getValue(BLOOMING)) {
            return;
        }
        p_60496_.setBlockAndUpdate(p_60497_, p_60495_.setValue(BLOOMING, false));
        p_60496_.playSound(null, p_60497_, Heartflowers.HEART_FLOWER_PICKUP.get(), SoundSource.BLOCKS, 1.0F, 0.9F + p_60496_.random.nextFloat() * 0.2F);
        if (p_60496_ instanceof ServerLevel server) {
            Vec3 off = p_60495_.getOffset(p_60496_, p_60497_);
            double x = p_60497_.getX() + 0.5 + off.x;
            double y = p_60497_.getY() + 0.5;
            double z = p_60497_.getZ() + 0.5 + off.z;
            server.sendParticles(Heartflowers.HEART_PETAL.get(), x, y, z, 10, 0.2, 0.15, 0.2, 0.04);
        }
        if (p_60498_ instanceof LivingEntity entity) {
            entity.heal(entity.getMaxHealth() * 0.2F);
        }
    }

    @Override
    public void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(BLOOMING);
    }
}
