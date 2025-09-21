package com.example.item;

import com.example.TemplateMod;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {

    public static final Item HEART = registryItems("heart", new Item(new FabricItemSettings()));
    public static final Item ROW_HEART = registryItems("row_heart", new Item(new FabricItemSettings()));

    public static Item registryItems(String id, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(TemplateMod.MOD_ID, id), item);
    }

    public static void registryModItems() {
        TemplateMod.LOGGER.info("registering ModItems for " + TemplateMod.MOD_ID);
    }

}
