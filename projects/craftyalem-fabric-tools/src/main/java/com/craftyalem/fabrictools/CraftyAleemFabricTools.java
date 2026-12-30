package com.craftyalem.fabrictools;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CraftyAleemFabricTools implements ModInitializer {
    public static final String MOD_ID = "craftyalem_fabric_tools";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Item CRAFTYALEEM_TEST_TOOL = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "craftyalem_test_tool"),
            new Item(new Item.Settings())
    );

    @Override
    public void onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS)
                .register(entries -> entries.add(CRAFTYALEEM_TEST_TOOL));

        LOGGER.info("CraftyAleem Fabric Tools initialized.");
    }
}
