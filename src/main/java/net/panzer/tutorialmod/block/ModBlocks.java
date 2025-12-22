/**
 * Panzer541
 */

package net.panzer.tutorialmod.block;

import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.panzer.tutorialmod.TutorialMod;
import net.panzer.tutorialmod.item.ModItems;

import java.util.function.Supplier;

public class ModBlocks {
    /**
     * Data fields
     */
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, TutorialMod.MOD_ID);

    //This is the first block to register. To do so, the helper method below is utilized.
    //Notice that the supplier specifies the creation of a new block instance with a specific block behaviour.
    public static final RegistryObject<Block> CHROMODITE_BLOCK = registerBlock("chromodite_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.AMETHYST)));

    public static final RegistryObject<Block> RAW_CHROMODITE_BLOCK = registerBlock("raw_chromodite_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(3f)
                    .requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> CHROMODITE_ORE = registerBlock("chromodite_ore",
            () -> new DropExperienceBlock(UniformInt.of(2,4), BlockBehaviour.Properties.of()
                    .strength(4f)
                    .requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> CHROMODITE_DEEPSLATE_ORE = registerBlock("chromodite_deepslate_ore",
            () -> new DropExperienceBlock(UniformInt.of(3,5), BlockBehaviour.Properties.of()
                    .strength(5f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.DEEPSLATE)));

    public static final RegistryObject<Block> RED_PHOSPHORUS_BLOCK = registerBlock("red_phosphorus_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(3f)
                    .requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> WHITE_PHOSPHORUS_BLOCK = registerBlock("white_phosphorus_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(3f)
                    .requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> BLACK_PHOSPHORUS_BLOCK = registerBlock("black_phosphorus_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(3f)
                    .requiresCorrectToolForDrops()));

    /**
     * This method register the physical block in the DeferredRegister of blocks.
     * @param name as the name of the block.
     * @param block as an instance of the Supplier interface.
     * @return a RegistryObject<T> (a block).
     * @param <T> as a generic class extending the Block class
     */
    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block){
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    /**
     * This method is a helper method used to register blocks in the Items Register.
     * @param name as the name of the block
     * @param block as a RegistryObject<T> representing the block.
     * @param <T> as a generic class extending the Block class
     */
    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block){
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    /**
     * This method associates the class' DeferredRegister with the specified IEventBus
     * @param eventBus as the IEventBus to register the blocks.
     */
    public static void register(IEventBus eventBus){
        BLOCKS.register(eventBus);
    }
}
