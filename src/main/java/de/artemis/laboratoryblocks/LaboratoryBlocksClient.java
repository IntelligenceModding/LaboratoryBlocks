package de.artemis.laboratoryblocks;

import de.artemis.laboratoryblocks.common.particle.ApplyingGlowstoneParticle;
import de.artemis.laboratoryblocks.common.particle.RemovingModifierParticle;
import de.artemis.laboratoryblocks.common.registry.ModParticles;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

@Mod(value = LaboratoryBlocks.MOD_ID, dist = Dist.CLIENT)
public class LaboratoryBlocksClient {
    private static final DependentDeferredRegister.ParticleProviders PARTICLE_PROVIDERS =
            DependentDeferredRegister.createParticleProviders(LaboratoryBlocks.MOD_ID);

    static {
        PARTICLE_PROVIDERS.registerSpriteRegistration(ModParticles.APPLYING_GLOWSTONE_PARTICLE, ApplyingGlowstoneParticle.Provider::new);
        PARTICLE_PROVIDERS.registerSpriteRegistration(ModParticles.REMOVING_MODIFIER_PARTICLE, RemovingModifierParticle.Provider::new);
    }

    public LaboratoryBlocksClient(IEventBus modEventBus) {
        PARTICLE_PROVIDERS.register(modEventBus);
    }
}
