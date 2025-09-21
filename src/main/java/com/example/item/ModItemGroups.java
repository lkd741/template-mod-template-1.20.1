package com.example.item;

import com.example.TemplateMod;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {

    public static final String ITEM_GROUP_NAME = "itemgroup.heart";

    public static final ItemGroup ITEM_GROUPS  = Registry.register(Registries.ITEM_sGROUP,
            new Identifier(TemplateMod.MOD_ID, "heart"),
            FabricItemGroup.builder().displayName(Text.translatable(ITEM_GROUP_NAME))
                    .icon(()->new ItemStack(ModItems.HEART))
                    .entries(((displayContext, entries) -> {
                        entries.add(ModItems.HEART);
                        entries.add(ModItems.ROW_HEART);
                    }))
                    .build());

    public static void registryModItemGroups() {
        TemplateMod.LOGGER.info("registering ModItemGroups for " + TemplateMod.MOD_ID );
    }

}
