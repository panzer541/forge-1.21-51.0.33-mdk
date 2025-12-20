/**
 * Panzer541
 */

package net.panzer.tutorialmod.item;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.panzer.tutorialmod.TutorialMod;

public class ModItems {
    /**
     * Data fields
     */
    //DeferredRegister is a class that registers items (or any other MC identity) in the game under a specific mod ID.
    //A list given to MC at a specific time when needed in the program.
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, TutorialMod.MOD_ID);

    //Concrete item object to register in the register.
    //Parameters to register are a String representing the name of teh item and a supplier.
    //Supplier is an interface telling Forge how to create item. It has default MC properties.
    public static final RegistryObject<Item> CHROMODITE = ITEMS.register("chromodite", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RAW_CHROMODITE = ITEMS.register("raw_chromodite", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RED_PHOSPHORUS = ITEMS.register("red_phosphorus", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> BLACK_PHOSPHORUS = ITEMS.register("black_phosphorus", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> WHITE_PHOSPHORUS = ITEMS.register("white_phosphorus", () -> new Item(new Item.Properties()));

    /**
     * Registers all items in this mod with the given event bus.
     *
     * In Minecraft Forge, an {@link IEventBus} is a system that allows mods to listen to
     * and respond to specific events during the game's loading and runtime process.
     * By registering the DeferredRegister with the event bus, Forge will automatically
     * call the necessary code at the correct stage to create and register all items
     * defined in this mod.
     *
     * @param eventBus the event bus to register this mod's items.
     */
    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
