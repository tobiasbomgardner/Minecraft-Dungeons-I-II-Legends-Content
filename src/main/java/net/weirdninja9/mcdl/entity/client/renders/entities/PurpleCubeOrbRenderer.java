package net.weirdninja9.mcdl.entity.client.renders.entities;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

public class PurpleCubeOrbRenderer extends EntityRenderer<ExperienceOrb> {
    private static final ResourceLocation WHITE_TEX = new ResourceLocation("minecraft", "textures/misc/white.png");

    public PurpleCubeOrbRenderer(EntityRendererProvider.Context context) {
        super(context);
        shadowRadius = 0.0F;
        shadowStrength = 0.0F;
    }

    @Override
    protected int getBlockLightLevel(ExperienceOrb entity, BlockPos pos) {
        return 15; // Fullbright glow
    }

    @Override
    public void render(ExperienceOrb orb, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        double ix = Mth.lerp(partialTicks, orb.xo, orb.getX());
        double iy = Mth.lerp(partialTicks, orb.yo, orb.getY()) + 0.08D;
        double iz = Mth.lerp(partialTicks, orb.zo, orb.getZ());

        poseStack.pushPose();
        poseStack.translate(0.0D, 0.08D, 0.0D);

        float spin = (orb.tickCount + partialTicks) * 14.0F;
        poseStack.mulPose(Axis.YP.rotationDegrees(spin));
        poseStack.mulPose(Axis.XP.rotationDegrees(spin * 0.7F));

        // Smaller glowing purple cube
        float r = 0.055F;
        // RenderType.eyes() is 100% unlit fullbright glow in all lighting conditions
        VertexConsumer vc = buffer.getBuffer(RenderType.eyes(WHITE_TEX));
        PoseStack.Pose pose = poseStack.last();
        Matrix4f mat = pose.pose();
        Matrix3f norm = pose.normal();

        int red = 200, green = 95, blue = 255, alpha = 255;

        drawQuad(vc, mat, norm, -r, -r,  r,   r, -r,  r,   r,  r,  r,  -r,  r,  r,  0,  0,  1, red, green, blue, alpha);
        drawQuad(vc, mat, norm,  r, -r, -r,  -r, -r, -r,  -r,  r, -r,   r,  r, -r,  0,  0, -1, red, green, blue, alpha);
        drawQuad(vc, mat, norm, -r, -r, -r,  -r, -r,  r,  -r,  r,  r,  -r,  r, -r, -1,  0,  0, red, green, blue, alpha);
        drawQuad(vc, mat, norm,  r, -r,  r,   r, -r, -r,   r,  r, -r,   r,  r,  r,  1,  0,  0, red, green, blue, alpha);
        drawQuad(vc, mat, norm, -r,  r,  r,   r,  r,  r,   r,  r, -r,  -r,  r, -r,  0,  1,  0, red, green, blue, alpha);
        drawQuad(vc, mat, norm, -r, -r, -r,   r, -r, -r,   r, -r,  r,  -r, -r,  r,  0, -1,  0, red, green, blue, alpha);

        poseStack.popPose();
    }

    private static void drawQuad(VertexConsumer vc, Matrix4f mat, Matrix3f norm, float x1, float y1, float z1, float x2, float y2,
                                 float z2, float x3, float y3, float z3, float x4, float y4, float z4, float nx, float ny, float nz,
                                 int r, int g, int b, int a) {
        vc.vertex(mat, x1, y1, z1).color(r, g, b, a).uv(0, 1).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(0xF000F0).normal(norm, nx, ny, nz).endVertex();
        vc.vertex(mat, x2, y2, z2).color(r, g, b, a).uv(1, 1).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(0xF000F0).normal(norm, nx, ny, nz).endVertex();
        vc.vertex(mat, x3, y3, z3).color(r, g, b, a).uv(1, 0).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(0xF000F0).normal(norm, nx, ny, nz).endVertex();
        vc.vertex(mat, x4, y4, z4).color(r, g, b, a).uv(0, 0).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(0xF000F0).normal(norm, nx, ny, nz).endVertex();
    }

    @Override
    public ResourceLocation getTextureLocation(ExperienceOrb entity) {
        return WHITE_TEX;
    }
}