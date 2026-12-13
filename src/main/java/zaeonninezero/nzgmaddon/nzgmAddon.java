package zaeonninezero.nzgmaddon;

import zaeonninezero.nzgmaddon.init.*;
import zaeonninezero.nzgmaddon.client.CreativeGunVariantManager;
import com.mrcrayfish.guns.init.ModDataComponents;
import com.mrcrayfish.guns.item.GunItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(nzgmAddon.MOD_ID)
public final class nzgmAddon {
    public static final String MOD_ID = "nzgmaddon";
    private static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);
    static {
        TABS.register("nzgmaddon", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.nzgmaddon"))
            .icon(() -> loaded(initItems.REVOLVER.get().getDefaultInstance()))
            .displayItems((params, out) -> {
                initItems.ITEMS.getEntries().forEach(holder -> out.accept(loaded(holder.get().getDefaultInstance())));
                CreativeGunVariantManager.addItemVariants(out::accept);
            }).build());
    }
    private static ItemStack loaded(ItemStack stack) {
        if (stack.getItem() instanceof GunItem gun) {
            stack.set(ModDataComponents.AMMO_COUNT, gun.getGun().getGeneral().getMaxAmmo());
        }
        return stack;
    }
    public nzgmAddon(IEventBus bus) {
        initItems.ITEMS.register(bus);
        initSounds.SOUNDS.register(bus);
        TABS.register(bus);
    }
}
