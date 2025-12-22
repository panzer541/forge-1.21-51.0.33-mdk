/**
 * Panzer541
 */

package net.panzer.tutorialmod.tab;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.panzer.tutorialmod.TutorialMod;
import net.panzer.tutorialmod.block.ModBlocks;
import net.panzer.tutorialmod.item.ModItems;

public class ModCreativeModeTabs {
    /**
     * Data fields
     */
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TutorialMod.MOD_ID);

    //This is the first tab to register. To do so, a name alongside a supplier is required.
    //The supplier must specify elements such as an icon, a title, and the items to display.
    public static final RegistryObject<CreativeModeTab> SPECIAL_MINERALS_TAB =
            CREATIVE_MODE_TABS.register("special_minerals_tab", () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.CHROMODITE.get()))
                    .title(Component.translatable("creativetab.tutorialmod.special_minerals"))
                    .displayItems((itemDisplayParameters, tabOutput) -> {
                        tabOutput.accept(ModItems.CHROMODITE.get());
                        tabOutput.accept(ModItems.RAW_CHROMODITE.get());
                        tabOutput.accept(ModItems.RED_PHOSPHORUS.get());
                        tabOutput.accept(ModItems.WHITE_PHOSPHORUS.get());
                        tabOutput.accept(ModItems.BLACK_PHOSPHORUS.get());
                    }).build());

    //Notice the added withTabsBefore method specifies what tabs to load before.
    //After all, tab creation in minecraft is randomized. If you create more than one tab, their order will be random.
    public static final RegistryObject<CreativeModeTab> SPECIAL_MINERALS_BLOCKS_TAB =
            CREATIVE_MODE_TABS.register("special_minerals_blocks_tab", () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModBlocks.CHROMODITE_BLOCK.get()))
                    .withTabsBefore(SPECIAL_MINERALS_TAB.getId())
                    .title(Component.translatable("creativetab.tutorialmod.special_minerals_blocks"))
                    .displayItems((itemDisplayParameters, tabOutput) -> {
                        tabOutput.accept(ModBlocks.CHROMODITE_BLOCK.get());
                        tabOutput.accept(ModBlocks.RAW_CHROMODITE_BLOCK.get());
                        tabOutput.accept(ModBlocks.CHROMODITE_ORE.get());
                        tabOutput.accept(ModBlocks.CHROMODITE_DEEPSLATE_ORE.get());
                        tabOutput.accept(ModBlocks.RED_PHOSPHORUS_BLOCK.get());
                        tabOutput.accept(ModBlocks.WHITE_PHOSPHORUS_BLOCK.get());
                        tabOutput.accept(ModBlocks.BLACK_PHOSPHORUS_BLOCK.get());
                    }).build());


    /**
     * This method associates the class' DeferredRegister with the specified IEventBus
     * @param eventBus as the IEventBus to register the tabs.
     */
    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
