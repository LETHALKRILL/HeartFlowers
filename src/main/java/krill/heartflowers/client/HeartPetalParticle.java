package krill.heartflowers.client;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.core.particles.SimpleParticleType;

public class HeartPetalParticle extends TextureSheetParticle {
    private final boolean flipu;
    private final boolean flipv;
    private final float spin;

    HeartPetalParticle(ClientLevel level, double x, double y, double z, double xd, double yd, double zd, SpriteSet sprites) {
        super(level, x, y, z);
        pickSprite(sprites);
        this.xd = xd;
        this.yd = yd + 0.06;
        this.zd = zd;
        flipu = random.nextBoolean();
        flipv = random.nextBoolean();
        roll = random.nextFloat() * ((float) Math.PI * 2F);
        oRoll = roll;
        spin = (random.nextFloat() - 0.5F) * 0.3F;
        quadSize = 0.05F + random.nextFloat() * 0.04F;
        gravity = 0.3F;
        friction = 0.92F;
        lifetime = 30 + random.nextInt(20);
    }

    @Override
    public void tick() {
        oRoll = roll;
        if (!onGround) {
            roll += spin;
        }
        super.tick();
    }

    @Override
    protected float getU0() {
        return flipu ? super.getU1() : super.getU0();
    }

    @Override
    protected float getU1() {
        return flipu ? super.getU0() : super.getU1();
    }

    @Override
    protected float getV0() {
        return flipv ? super.getV1() : super.getV0();
    }

    @Override
    protected float getV1() {
        return flipv ? super.getV0() : super.getV1();
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_OPAQUE;
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double xd, double yd, double zd) {
            return new HeartPetalParticle(level, x, y, z, xd, yd, zd, sprites);
        }
    }
}
