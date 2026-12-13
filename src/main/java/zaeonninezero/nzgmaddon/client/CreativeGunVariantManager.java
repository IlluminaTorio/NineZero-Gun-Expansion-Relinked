package zaeonninezero.nzgmaddon.client;

import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import zaeonninezero.nzgmaddon.init.initItems;

public class CreativeGunVariantManager
{
	public static void addItemVariants(java.util.function.Consumer<ItemStack> items)
    {
        // Submachine Gun, Variant 1
    	ItemStack smg_1 = new ItemStack(initItems.SUBMACHINE_GUN.get());
    	{
    		CompoundTag tag = com.mrcrayfish.guns.util.GunItemData.getTag(smg_1);
        	tag.putInt("AmmoCount", initItems.SUBMACHINE_GUN.get().getGun().getGeneral().getMaxAmmo());
    		tag.putInt("BaseVariant", 1);
            com.mrcrayfish.guns.util.GunItemData.setTag(smg_1, tag);
        }
        items.accept(smg_1);
    	
    	
    	// Pump Shotgun, Variant 1
    	ItemStack pumpshotgun_1 = new ItemStack(initItems.PUMP_SHOTGUN.get());
    	{
    		CompoundTag tag = com.mrcrayfish.guns.util.GunItemData.getTag(pumpshotgun_1);
        	tag.putInt("AmmoCount", initItems.PUMP_SHOTGUN.get().getGun().getGeneral().getMaxAmmo());
    		pumpshotgun_1.set(net.minecraft.core.component.DataComponents.CUSTOM_MODEL_DATA, new net.minecraft.world.item.component.CustomModelData(1));
            com.mrcrayfish.guns.util.GunItemData.setTag(pumpshotgun_1, tag);
        }
        items.accept(pumpshotgun_1);
    	// Pump Shotgun, Variant 2
    	ItemStack pumpshotgun_2 = new ItemStack(initItems.PUMP_SHOTGUN.get());
    	{
    		CompoundTag tag = com.mrcrayfish.guns.util.GunItemData.getTag(pumpshotgun_2);
        	tag.putInt("AmmoCount", initItems.PUMP_SHOTGUN.get().getGun().getGeneral().getMaxAmmo());
    		tag.putInt("BaseVariant", 1);
    		tag.putInt("HeatShield", 1);
            com.mrcrayfish.guns.util.GunItemData.setTag(pumpshotgun_2, tag);
        }
        items.accept(pumpshotgun_2);
    	
    	
    	// Heavy Assault Rifle, Variant 1
    	ItemStack heavyar_1 = new ItemStack(initItems.HEAVY_ASSAULT_RIFLE.get());
    	{
    		CompoundTag tag = com.mrcrayfish.guns.util.GunItemData.getTag(heavyar_1);
        	tag.putInt("AmmoCount", initItems.HEAVY_ASSAULT_RIFLE.get().getGun().getGeneral().getMaxAmmo());
    		tag.putInt("BaseVariant", 1);
            com.mrcrayfish.guns.util.GunItemData.setTag(heavyar_1, tag);
        }
        items.accept(heavyar_1);
    	
    	
    	// Battle Rifle, Variant 1
    	ItemStack battlerifle_1 = new ItemStack(initItems.BATTLE_RIFLE.get());
    	{
    		CompoundTag tag = com.mrcrayfish.guns.util.GunItemData.getTag(battlerifle_1);
        	tag.putInt("AmmoCount", initItems.BATTLE_RIFLE.get().getGun().getGeneral().getMaxAmmo());
    		tag.putInt("SightVariant", 1);
            com.mrcrayfish.guns.util.GunItemData.setTag(battlerifle_1, tag);
        }
        items.accept(battlerifle_1);
    	
    	
    	// Lever-Action Rifle, Variant 1
    	ItemStack leverrifle_1 = new ItemStack(initItems.LEVER_ACTION_RIFLE.get());
    	{
    		CompoundTag tag = com.mrcrayfish.guns.util.GunItemData.getTag(leverrifle_1);
        	tag.putInt("AmmoCount", initItems.LEVER_ACTION_RIFLE.get().getGun().getGeneral().getMaxAmmo());
    		tag.putInt("BaseVariant", 1);
            com.mrcrayfish.guns.util.GunItemData.setTag(leverrifle_1, tag);
        }
        items.accept(leverrifle_1);
    	
    	
    	// Infantry Rifle, Variant 1
    	ItemStack infantryrifle_1 = new ItemStack(initItems.INFANTRY_RIFLE.get());
    	{
    		CompoundTag tag = com.mrcrayfish.guns.util.GunItemData.getTag(infantryrifle_1);
        	tag.putInt("AmmoCount", initItems.INFANTRY_RIFLE.get().getGun().getGeneral().getMaxAmmo());
    		tag.putInt("BaseVariant", 1);
    		tag.putInt("ExtraRails", 1);
            com.mrcrayfish.guns.util.GunItemData.setTag(infantryrifle_1, tag);
        }
        items.accept(infantryrifle_1);
    	
    	
    	// Automatic Sniper Rifle, Variant 1
    	ItemStack autosniper_1 = new ItemStack(initItems.AUTOMATIC_SNIPER_RIFLE.get());
    	{
    		CompoundTag tag = com.mrcrayfish.guns.util.GunItemData.getTag(autosniper_1);
        	tag.putInt("AmmoCount", initItems.AUTOMATIC_SNIPER_RIFLE.get().getGun().getGeneral().getMaxAmmo());
    		tag.putInt("BaseVariant", 1);
            com.mrcrayfish.guns.util.GunItemData.setTag(autosniper_1, tag);
        }
        items.accept(autosniper_1);
    	// Automatic Sniper Rifle, Variant 2
    	ItemStack autosniper_2 = new ItemStack(initItems.AUTOMATIC_SNIPER_RIFLE.get());
    	{
    		CompoundTag tag = com.mrcrayfish.guns.util.GunItemData.getTag(autosniper_2);
        	tag.putInt("AmmoCount", initItems.AUTOMATIC_SNIPER_RIFLE.get().getGun().getGeneral().getMaxAmmo());
    		tag.putInt("BaseVariant", 1);
    		tag.putInt("HandguardVariant", 1);
            com.mrcrayfish.guns.util.GunItemData.setTag(autosniper_2, tag);
        }
        items.accept(autosniper_2);
    	
    	
    	// Bolt-Action Rifle, Variant 1
    	ItemStack boltrifle_1 = new ItemStack(initItems.BOLT_ACTION_RIFLE.get());
    	{
    		CompoundTag tag = com.mrcrayfish.guns.util.GunItemData.getTag(boltrifle_1);
        	tag.putInt("AmmoCount", initItems.BOLT_ACTION_RIFLE.get().getGun().getGeneral().getMaxAmmo());
    		tag.putInt("BaseVariant", 1);
            com.mrcrayfish.guns.util.GunItemData.setTag(boltrifle_1, tag);
        }
        items.accept(boltrifle_1);
    	// Bolt-Action Rifle, Variant 2
    	ItemStack boltrifle_2 = new ItemStack(initItems.BOLT_ACTION_RIFLE.get());
    	{
    		CompoundTag tag = com.mrcrayfish.guns.util.GunItemData.getTag(boltrifle_2);
        	tag.putInt("AmmoCount", initItems.BOLT_ACTION_RIFLE.get().getGun().getGeneral().getMaxAmmo());
    		tag.putInt("BaseVariant", 2);
            com.mrcrayfish.guns.util.GunItemData.setTag(boltrifle_2, tag);
        }
        items.accept(boltrifle_2);
    }
}