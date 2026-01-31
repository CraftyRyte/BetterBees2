package me.craftyryte.betterbees2;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class ModItems {

    // register macrofucntion

    public static <GenericItem extends Item> GenericItem register(String name, Function<Item.Properties, GenericItem> itemFactory, Item.Properties itemSettings){

        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Betterbees2.MOD_ID, name));

        GenericItem item = itemFactory.apply(itemSettings.setId(itemKey));

        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    // Items
    public static final Item JAR = register("jar", Item::new, new Item.Properties().spawnEgg(EntityType.BEE));

    public static <GenericItem extends Item> void addToItemGroup(GenericItem item, ResourceKey<CreativeModeTab> itemGroup){
        ItemGroupEvents.modifyEntriesEvent(itemGroup).register((itemgr)->itemgr.accept(item));
    }


    public static void initialize(){
        addToItemGroup(JAR, CreativeModeTabs.FUNCTIONAL_BLOCKS);
    }

}
