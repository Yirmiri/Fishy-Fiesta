package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.RunicLib;
import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.world.item.crafting.Ingredient;
import net.yirmiri.fishy_fiesta.FishyFiesta;

import java.util.EnumMap;
import java.util.List;
import java.util.function.Supplier;

public class FFArmorMaterials extends ArmorMaterials {
    public static final Holder<ArmorMaterial> ILMENITE = register("ilmenite", () -> new ArmorMaterial(Util.make(
            new EnumMap<>(ArmorItem.Type.class), map -> {
                map.put(ArmorItem.Type.BOOTS, 2);
                map.put(ArmorItem.Type.LEGGINGS, 5);
                map.put(ArmorItem.Type.CHESTPLATE, 7);
                map.put(ArmorItem.Type.HELMET, 2);
            }), 17, SoundEvents.ARMOR_EQUIP_NETHERITE, () -> Ingredient.of(FFItems.ILMENITE_INGOT.get()),
                    List.of(new ArmorMaterial.Layer(RunicLib.customid(FishyFiesta.MOD_ID, "ilmenite"))), 0.5F, 0.0F));

    public static Holder<ArmorMaterial> register(String id, Supplier<ArmorMaterial> material) {
        return RLServices.REGISTRY.registerForHolder(BuiltInRegistries.ARMOR_MATERIAL, FishyFiesta.MOD_ID, id, material.get());
    }

    public static void load() {
    }
}