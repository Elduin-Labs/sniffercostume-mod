package com.elduin.sniffercostume;

import net.fabricmc.api.ModInitializer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.Map;

public class SnifferCostume implements ModInitializer {
    public static final String MOD_ID = "sniffercostume";

    // The asset id ties every piece to assets/sniffercostume/equipment/sniffer.json,
    // which is what actually paints the outfit onto the player model.
    public static final RegistryKey<EquipmentAsset> SNIFFER_ASSET =
        RegistryKey.of(EquipmentAssetKeys.REGISTRY_KEY, id("sniffer"));

    // Leather-tier protection. The point of this set is how it looks, not survivability.
    public static final ArmorMaterial SNIFFER_MATERIAL = new ArmorMaterial(
        7,
        Map.of(
            EquipmentType.HELMET, 1,
            EquipmentType.CHESTPLATE, 3,
            EquipmentType.LEGGINGS, 2,
            EquipmentType.BOOTS, 1
        ),
        15,
        SoundEvents.ITEM_ARMOR_EQUIP_LEATHER,
        0.0F,
        0.0F,
        ItemTags.REPAIRS_LEATHER_ARMOR,
        SNIFFER_ASSET
    );

    public static final Item SNIFFER_HELMET     = armor("sniffer_helmet", EquipmentType.HELMET);
    public static final Item SNIFFER_CHESTPLATE = armor("sniffer_chestplate", EquipmentType.CHESTPLATE);
    public static final Item SNIFFER_LEGGINGS   = armor("sniffer_leggings", EquipmentType.LEGGINGS);
    public static final Item SNIFFER_BOOTS      = armor("sniffer_boots", EquipmentType.BOOTS);

    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }

    private static Item armor(String name, EquipmentType type) {
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id(name));
        Item item = new Item(new Item.Settings()
            .registryKey(key)
            .armor(SNIFFER_MATERIAL, type)
            .maxCount(1));
        return Registry.register(Registries.ITEM, key, item);
    }

    @Override
    public void onInitialize() {
        RegistryKey<ItemGroup> groupKey = RegistryKey.of(RegistryKeys.ITEM_GROUP, id("sniffer"));
        ItemGroup group = ItemGroup.create(null, -1)
            .displayName(Text.translatable("itemGroup.sniffercostume.sniffer"))
            .icon(() -> SNIFFER_HELMET.getDefaultStack())
            .entries((ctx, entries) -> {
                entries.add(SNIFFER_HELMET);
                entries.add(SNIFFER_CHESTPLATE);
                entries.add(SNIFFER_LEGGINGS);
                entries.add(SNIFFER_BOOTS);
            })
            .build();
        Registry.register(Registries.ITEM_GROUP, groupKey, group);
    }
}
