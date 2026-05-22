package com.magistumod.render;

import com.magistumod.Reference;
import com.magistumod.entity.EntityFactionSoldier;
import com.magistumod.entity.EnumFactions;

import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderBiped;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;
import net.minecraft.util.ResourceLocation;

/**
 * Faction-aware renderer that loads appropriate skin based on faction
 */
public class RenderFactionSoldier extends RenderBiped<EntityFactionSoldier> {

    private static final ResourceLocation USA_SKIN = new ResourceLocation(Reference.MODID + ":textures/entity/usa.png");
    private static final ResourceLocation BRITAIN_SKIN = new ResourceLocation(Reference.MODID + ":textures/entity/britain.png");
    private static final ResourceLocation SOVIET_SKIN = new ResourceLocation(Reference.MODID + ":textures/entity/soviet.png");
    private static final ResourceLocation GERMANY_SKIN = new ResourceLocation(Reference.MODID + ":textures/entity/germany.png");
    private static final ResourceLocation ITALY_SKIN = new ResourceLocation(Reference.MODID + ":textures/entity/italy.png");
    private static final ResourceLocation JAPAN_SKIN = new ResourceLocation(Reference.MODID + ":textures/entity/japan.png");
    private static final ResourceLocation DEFAULT_SKIN = new ResourceLocation(Reference.MODID + ":textures/entity/soldier.png");

    public RenderFactionSoldier(RenderManager manager, ModelBiped model, float shadowSize) {
        super(manager, model, shadowSize);
        this.addLayer(new LayerBipedArmor(this));
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityFactionSoldier entity) {
        if (entity == null || entity.getFaction() == null) {
            return DEFAULT_SKIN;
        }

        switch (entity.getFaction()) {
            case USA:
                return USA_SKIN;
            case BRITAIN:
                return BRITAIN_SKIN;
            case SOVIET:
                return SOVIET_SKIN;
            case GERMANY:
                return GERMANY_SKIN;
            case ITALY:
                return ITALY_SKIN;
            case JAPAN:
                return JAPAN_SKIN;
            default:
                return DEFAULT_SKIN;
        }
    }

    @Override
    protected void preRenderCallback(EntityFactionSoldier entity, float partialTickTime) {
        GlStateManager.scale(0.95F, 0.95F, 0.95F);
    }
}
