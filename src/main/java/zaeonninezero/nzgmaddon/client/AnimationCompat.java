package zaeonninezero.nzgmaddon.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.player.Player;

/** CGM Unofficial supplies standard firing/reload; CGM Expanded's optional animation channels are absent. */
public final class AnimationCompat {
    private AnimationCompat() {}
    public static boolean hasAnimation(String type, ItemStack stack) { return false; }
    public static String getSmartAnimationType(ItemStack stack, Player player, float partial, Object... unused) { return ""; }
    public static Vec3 getSmartAnimationTrans(ItemStack stack, Player player, float partial, String part) { return Vec3.ZERO; }
    public static Vec3 getSmartAnimationRot(ItemStack stack, Player player, float partial, String part) { return Vec3.ZERO; }
    public static Vec3 getSmartAnimationRotOffset(ItemStack stack, Player player, float partial, String part) { return Vec3.ZERO; }
    public static float getAnimationValue(String type, ItemStack stack, float progress, String part, String key) { return 0; }
    public static void rotateAroundOffset(PoseStack pose, Vec3 rotations, Vec3 offset) {
        pose.translate(offset.x / 16, offset.y / 16, offset.z / 16);
        pose.mulPose(Axis.XP.rotationDegrees((float) rotations.x));
        pose.mulPose(Axis.YP.rotationDegrees((float) rotations.y));
        pose.mulPose(Axis.ZP.rotationDegrees((float) rotations.z));
        pose.translate(-offset.x / 16, -offset.y / 16, -offset.z / 16);
    }
}
