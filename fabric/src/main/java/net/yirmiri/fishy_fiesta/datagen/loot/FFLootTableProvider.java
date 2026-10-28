package net.yirmiri.fishy_fiesta.datagen.loot;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.MultifaceBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.storage.loot.IntRange;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.LimitCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

import java.util.concurrent.CompletableFuture;

public class FFLootTableProvider extends FabricBlockLootTableProvider {
    public FFLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        HolderLookup.RegistryLookup<Enchantment> registryLookup = registries.lookupOrThrow(Registries.ENCHANTMENT);

        dropSelf(FFBlocks.FISH_PLAQUE.get());

        add(FFBlocks.BARNACLES.get(), this::createNormalMultifaceBlockDrops);

        dropSelf(FFBlocks.ILMENITE_GRATE.get());
        dropSelf(FFBlocks.VALVE.get());

        dropSelf(FFBlocks.RIVER_ROCKS.get());
        addDyedBlocks();

        dropSelf(FFBlocks.PITCH_BLOCK.get());
        dropSelf(FFBlocks.PITCH_BRICKS.get());
        dropSelf(FFBlocks.PITCH_BRICK_STAIRS.get());
        add(FFBlocks.PITCH_BRICK_SLAB.get(), createSlabItemTable(FFBlocks.PITCH_BRICK_SLAB.get()));

        dropSelf(FFBlocks.BLUEPETRA.get());
        dropSelf(FFBlocks.BLUEPETRA_STAIRS.get());
        add(FFBlocks.BLUEPETRA_SLAB.get(), createSlabItemTable(FFBlocks.BLUEPETRA_SLAB.get()));
        dropSelf(FFBlocks.BLUEPETRA_WALL.get());

        dropSelf(FFBlocks.POLISHED_BLUEPETRA.get());
        dropSelf(FFBlocks.POLISHED_BLUEPETRA_STAIRS.get());
        add(FFBlocks.POLISHED_BLUEPETRA_SLAB.get(), createSlabItemTable(FFBlocks.POLISHED_BLUEPETRA_SLAB.get()));
        dropSelf(FFBlocks.POLISHED_BLUEPETRA_WALL.get());

        dropSelf(FFBlocks.BLUEPETRA_BRICKS.get());
        dropSelf(FFBlocks.BLUEPETRA_BRICK_STAIRS.get());
        add(FFBlocks.BLUEPETRA_BRICK_SLAB.get(), createSlabItemTable(FFBlocks.BLUEPETRA_BRICK_SLAB.get()));
        dropSelf(FFBlocks.BLUEPETRA_BRICK_WALL.get());

        dropSelf(FFBlocks.CLAM.get());

        dropSelf(FFBlocks.COLD_THERMOSLATE.get());
        dropSelf(FFBlocks.COLD_THERMOSLATE_STAIRS.get());
        add(FFBlocks.COLD_THERMOSLATE_SLAB.get(), createSlabItemTable(FFBlocks.COLD_THERMOSLATE_SLAB.get()));
        dropSelf(FFBlocks.COLD_THERMOSLATE_WALL.get());
        dropSelf(FFBlocks.COLD_THERMOSLATE_VENT.get());

        dropSelf(FFBlocks.WARM_THERMOSLATE.get());
        dropSelf(FFBlocks.WARM_THERMOSLATE_STAIRS.get());
        add(FFBlocks.WARM_THERMOSLATE_SLAB.get(), createSlabItemTable(FFBlocks.WARM_THERMOSLATE_SLAB.get()));
        dropSelf(FFBlocks.WARM_THERMOSLATE_WALL.get());
        dropSelf(FFBlocks.WARM_THERMOSLATE_VENT.get());

        dropSelf(FFBlocks.DUNE_SAND.get());
        dropSelf(FFBlocks.MOSSY_SANDSTONE.get());
        dropSelf(FFBlocks.MOSSY_CHISELED_SANDSTONE.get());
        dropSelf(FFBlocks.CRACKED_BLUEPETRA_BRICKS.get());

        dropSelf(FFBlocks.COLD_THERMOSLATE_BRICKS.get());
        dropSelf(FFBlocks.COLD_THERMOSLATE_BRICK_STAIRS.get());
        add(FFBlocks.COLD_THERMOSLATE_BRICK_SLAB.get(), createSlabItemTable(FFBlocks.COLD_THERMOSLATE_BRICK_SLAB.get()));
        dropSelf(FFBlocks.COLD_THERMOSLATE_BRICK_WALL.get());

        dropSelf(FFBlocks.WARM_THERMOSLATE_BRICKS.get());
        dropSelf(FFBlocks.WARM_THERMOSLATE_BRICK_STAIRS.get());
        add(FFBlocks.WARM_THERMOSLATE_BRICK_SLAB.get(), createSlabItemTable(FFBlocks.WARM_THERMOSLATE_BRICK_SLAB.get()));
        dropSelf(FFBlocks.WARM_THERMOSLATE_BRICK_WALL.get());

        dropSelf(FFBlocks.SILVER_PEARL_LANTERN.get());
        dropSelf(FFBlocks.MURKY_PEARL_LANTERN.get());
        dropSelf(FFBlocks.ROSE_PEARL_LANTERN.get());
        dropSelf(FFBlocks.SILVER_PEARL_BLOCK.get());
        dropSelf(FFBlocks.MURKY_PEARL_BLOCK.get());
        dropSelf(FFBlocks.ROSE_PEARL_BLOCK.get());
        dropSelf(FFBlocks.SILVER_SEA_GLASS.get());
        dropSelf(FFBlocks.MURKY_SEA_GLASS.get());
        dropSelf(FFBlocks.ROSE_SEA_GLASS.get());

        dropSelf(FFBlocks.PUFFER_BLOCK.get());

        dropSelf(FFBlocks.CRATE.get());
        dropSelf(FFBlocks.MOSSY_CRATE.get());
        dropSelf(FFBlocks.CHAINED_CRATE.get());

        dropSelf(FFBlocks.METAL_CRATE.get());
        dropSelf(FFBlocks.MOSSY_METAL_CRATE.get());
        dropSelf(FFBlocks.CHAINED_METAL_CRATE.get());

        dropSelf(FFBlocks.RUSTY_CRATE.get());
        dropSelf(FFBlocks.MOSSY_RUSTY_CRATE.get());
        dropSelf(FFBlocks.CHAINED_RUSTY_CRATE.get());

        dropSelf(FFBlocks.PERCEPTIVE_PRESSURE_PLATE.get());
        dropSelf(FFBlocks.ILMENITE_TRAPDOOR.get());
        add(FFBlocks.ILMENITE_DOOR.get(), createDoorTable(FFBlocks.ILMENITE_DOOR.get()));
        dropSelf(FFBlocks.ILMENITE_LADDER.get());

        dropWhenSilkTouch(FFBlocks.COD_ROE.get());
        dropWhenSilkTouch(FFBlocks.SALMON_ROE.get());
        dropWhenSilkTouch(FFBlocks.TROPICAL_FISH_ROE.get());
        dropWhenSilkTouch(FFBlocks.PUFFERFISH_ROE.get());
        dropWhenSilkTouch(FFBlocks.MACKEREL_ROE.get());
        dropWhenSilkTouch(FFBlocks.GOLDFISH_ROE.get());
        dropWhenSilkTouch(FFBlocks.SACABAMBASPIS_ROE.get());
        dropWhenSilkTouch(FFBlocks.TETRA_ROE.get());
        dropWhenSilkTouch(FFBlocks.BASS_ROE.get());
        dropWhenSilkTouch(FFBlocks.RED_SNAPPER_ROE.get());
        dropWhenSilkTouch(FFBlocks.CARBONFIN_ROE.get());
        dropWhenSilkTouch(FFBlocks.AMEFISH_ROE.get());
        dropWhenSilkTouch(FFBlocks.CARP_ROE.get());
        dropWhenSilkTouch(FFBlocks.SANDFISH_ROE.get());
        dropWhenSilkTouch(FFBlocks.SILVER_FISH_ROE.get());
        dropWhenSilkTouch(FFBlocks.TILAPIA_ROE.get());
        dropWhenSilkTouch(FFBlocks.MAGMAFIN_ROE.get());
        dropWhenSilkTouch(FFBlocks.SLIMEFISH_ROE.get());
        dropWhenSilkTouch(FFBlocks.STRATUSPAWN_ROE.get());
        dropWhenSilkTouch(FFBlocks.CUMULONIMBASS_ROE.get());
        dropWhenSilkTouch(FFBlocks.FUR_BEARING_TROUT_ROE.get());

        dropSelf(FFBlocks.RAW_ILMENITE_BLOCK.get());
        dropSelf(FFBlocks.ILMENITE_BLOCK.get());
        add(FFBlocks.ILMENITE_ORE.get(), this::createIlmeniteOreDrops);
        dropSelf(FFBlocks.ILMENITE_BARS.get());
        dropSelf(FFBlocks.ILMENITE_CHAIN.get());
        dropSelf(FFBlocks.CUT_ILMENITE.get());
        dropSelf(FFBlocks.CUT_ILMENITE_STAIRS.get());
        add(FFBlocks.CUT_ILMENITE_SLAB.get(), createSlabItemTable(FFBlocks.CUT_ILMENITE_SLAB.get()));
        dropSelf(FFBlocks.ILMENITE_TILES.get());
        dropSelf(FFBlocks.ILMENITE_TILE_STAIRS.get());
        add(FFBlocks.ILMENITE_TILE_SLAB.get(), createSlabItemTable(FFBlocks.ILMENITE_TILE_SLAB.get()));
        dropSelf(FFBlocks.ILMENITE_LAMP.get());
        dropSelf(FFBlocks.ILMENITE_PILLAR.get());
        dropSelf(FFBlocks.ILMENITE_BRICKS.get());
        dropSelf(FFBlocks.ILMENITE_BRICK_STAIRS.get());
        add(FFBlocks.ILMENITE_BRICK_SLAB.get(), createSlabItemTable(FFBlocks.ILMENITE_BRICK_SLAB.get()));
        dropSelf(FFBlocks.CHISELED_ILMENITE.get());

        dropSelf(FFBlocks.DISTURBANCE_RAIL.get());

        dropSelf(FFBlocks.TEPID_TETRITE.get());
        dropSelf(FFBlocks.TEPID_TETRITE_STAIRS.get());
        add(FFBlocks.TEPID_TETRITE_SLAB.get(), createSlabItemTable(FFBlocks.TEPID_TETRITE_SLAB.get()));
        dropSelf(FFBlocks.TEPID_TETRITE_WALL.get());
        dropSelf(FFBlocks.SMOOTH_TEPID_TETRITE.get());
        dropSelf(FFBlocks.SMOOTH_TEPID_TETRITE_STAIRS.get());
        add(FFBlocks.SMOOTH_TEPID_TETRITE_SLAB.get(), createSlabItemTable(FFBlocks.SMOOTH_TEPID_TETRITE_SLAB.get()));

        dropSelf(FFBlocks.MURKY_TETRITE.get());
        dropSelf(FFBlocks.MURKY_TETRITE_STAIRS.get());
        add(FFBlocks.MURKY_TETRITE_SLAB.get(), createSlabItemTable(FFBlocks.MURKY_TETRITE_SLAB.get()));
        dropSelf(FFBlocks.MURKY_TETRITE_WALL.get());
        dropSelf(FFBlocks.SMOOTH_MURKY_TETRITE.get());
        dropSelf(FFBlocks.SMOOTH_MURKY_TETRITE_STAIRS.get());
        add(FFBlocks.SMOOTH_MURKY_TETRITE_SLAB.get(), createSlabItemTable(FFBlocks.SMOOTH_MURKY_TETRITE_SLAB.get()));

        dropSelf(FFBlocks.CLEMENT_TETRITE.get());
        dropSelf(FFBlocks.CLEMENT_TETRITE_STAIRS.get());
        add(FFBlocks.CLEMENT_TETRITE_SLAB.get(), createSlabItemTable(FFBlocks.CLEMENT_TETRITE_SLAB.get()));
        dropSelf(FFBlocks.CLEMENT_TETRITE_WALL.get());
        dropSelf(FFBlocks.SMOOTH_CLEMENT_TETRITE.get());
        dropSelf(FFBlocks.SMOOTH_CLEMENT_TETRITE_STAIRS.get());
        add(FFBlocks.SMOOTH_CLEMENT_TETRITE_SLAB.get(), createSlabItemTable(FFBlocks.SMOOTH_CLEMENT_TETRITE_SLAB.get()));

        dropSelf(FFBlocks.ALGID_TETRITE.get());
        dropSelf(FFBlocks.ALGID_TETRITE_STAIRS.get());
        add(FFBlocks.ALGID_TETRITE_SLAB.get(), createSlabItemTable(FFBlocks.ALGID_TETRITE_SLAB.get()));
        dropSelf(FFBlocks.ALGID_TETRITE_WALL.get());
        dropSelf(FFBlocks.SMOOTH_ALGID_TETRITE.get());
        dropSelf(FFBlocks.SMOOTH_ALGID_TETRITE_STAIRS.get());
        add(FFBlocks.SMOOTH_ALGID_TETRITE_SLAB.get(), createSlabItemTable(FFBlocks.SMOOTH_ALGID_TETRITE_SLAB.get()));

        dropSelf(FFBlocks.CLOUD_BLOCK.get());
        dropSelf(FFBlocks.RAINY_CLOUD_BLOCK.get());
        dropSelf(FFBlocks.STORMY_CLOUD_BLOCK.get());

        add(FFBlocks.PINEAPPLE.get(), (block) -> createSilkTouchDispatchTable(block, applyExplosionDecay(block, LootItem.lootTableItem(FFItems.PINEAPPLE_SLICE.get())
                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 4.0F)))
                .apply(ApplyBonusCount.addUniformBonusCount(registryLookup.getOrThrow(Enchantments.FORTUNE)))
                .apply(LimitCount.limitCount(IntRange.upperBound(6))))));

        dropSelf(FFBlocks.PINEAPPLE_CROWN.get());
        dropSelf(FFBlocks.ANGLING_TABLE.get());

        dropSelf(FFBlocks.NOVAJELLY_TORCH.get());
        dropSelf(FFBlocks.SHOCKER.get());
        dropSelf(FFBlocks.NOVAJELLY_CANDLE.get());

        dropSelf(FFBlocks.PRISTINE_PRISMARINE.get());
        dropSelf(FFBlocks.PRISTINE_PRISMARINE_STAIRS.get());
        add(FFBlocks.PRISTINE_PRISMARINE_SLAB.get(), createSlabItemTable(FFBlocks.PRISTINE_PRISMARINE_SLAB.get()));

        dropSelf(FFBlocks.PRISMARINE_TILES.get());
        dropSelf(FFBlocks.PRISMARINE_TILE_STAIRS.get());
        add(FFBlocks.PRISMARINE_TILE_SLAB.get(), createSlabItemTable(FFBlocks.PRISMARINE_TILE_SLAB.get()));
        dropSelf(FFBlocks.PRISMARINE_TILE_WALL.get());

        dropSelf(FFBlocks.PRISTINE_DARK_PRISMARINE.get());
        dropSelf(FFBlocks.PRISTINE_DARK_PRISMARINE_STAIRS.get());
        add(FFBlocks.PRISTINE_DARK_PRISMARINE_SLAB.get(), createSlabItemTable(FFBlocks.PRISTINE_DARK_PRISMARINE_SLAB.get()));

        dropSelf(FFBlocks.DARK_PRISMARINE_TILES.get());
        dropSelf(FFBlocks.DARK_PRISMARINE_TILE_STAIRS.get());
        add(FFBlocks.DARK_PRISMARINE_TILE_SLAB.get(), createSlabItemTable(FFBlocks.DARK_PRISMARINE_TILE_SLAB.get()));
        dropSelf(FFBlocks.DARK_PRISMARINE_TILE_WALL.get());

        dropSelf(FFBlocks.DARK_PRISMARINE_BRICKS.get());
        dropSelf(FFBlocks.DARK_PRISMARINE_BRICK_STAIRS.get());
        add(FFBlocks.DARK_PRISMARINE_BRICK_SLAB.get(), createSlabItemTable(FFBlocks.DARK_PRISMARINE_BRICK_SLAB.get()));

        dropSelf(FFBlocks.CHISELED_PRISMARINE.get());
        dropSelf(FFBlocks.PRISMARINE_PILLAR.get());
        dropSelf(FFBlocks.CHISELED_DARK_PRISMARINE.get());
        dropSelf(FFBlocks.DARK_PRISMARINE_PILLAR.get());

        add(FFBlocks.DEEP_SEA_LANTERN.get(), (block) -> createSilkTouchDispatchTable(block, applyExplosionDecay(block, LootItem
                .lootTableItem(Items.PRISMARINE_CRYSTALS).apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 3.0F)))
                .apply(ApplyBonusCount.addUniformBonusCount(registryLookup.getOrThrow(Enchantments.FORTUNE)))
                .apply(LimitCount.limitCount(IntRange.range(1, 5))))));
        
        add(FFBlocks.GHOSTWEAVE.get(), block -> createSingleItemTableWithSilkTouch(block, FFBlocks.COLD_THERMOSLATE.get()));
        dropSelf(FFBlocks.GHOSTWEEDS.get());

        dropSelf(FFBlocks.VIOLA_BELLS.get());
        dropSelf(FFBlocks.BROMELIAD.get());
        add(FFBlocks.SCARLET_ROTALA.get(), block -> createSinglePropConditionTable(block, DoublePlantBlock.HALF, DoubleBlockHalf.LOWER));

        add(FFBlocks.SCARLET_SEAGRASS.get(), BlockLootSubProvider::createShearsOnlyDrop);
        add(FFBlocks.TALL_SCARLET_SEAGRASS.get(), createDoublePlantShearsDrop(FFBlocks.SCARLET_SEAGRASS.get()));
        dropSelf(FFBlocks.SCARLET_MOSS_BLOCK.get());
        dropSelf(FFBlocks.SCARLET_MOSS_CARPET.get());
        dropSelf(FFBlocks.SCARLET_KELP.get());
        dropOther(FFBlocks.SCARLET_KELP_PLANT.get(), FFBlocks.SCARLET_KELP.get());

        dropSelf(FFBlocks.SOLESTITE.get());
        dropSelf(FFBlocks.SOLESTITE_STAIRS.get());
        add(FFBlocks.SOLESTITE_SLAB.get(), createSlabItemTable(FFBlocks.SOLESTITE_SLAB.get()));
        dropSelf(FFBlocks.SOLESTITE_WALL.get());

        dropSelf(FFBlocks.SOLESTITE_BRICKS.get());
        dropSelf(FFBlocks.SOLESTITE_BRICK_STAIRS.get());
        add(FFBlocks.SOLESTITE_BRICK_SLAB.get(), createSlabItemTable(FFBlocks.SOLESTITE_BRICK_SLAB.get()));

        dropSelf(FFBlocks.DARK_SOLESTITE.get());
        dropSelf(FFBlocks.DARK_SOLESTITE_STAIRS.get());
        add(FFBlocks.DARK_SOLESTITE_SLAB.get(), createSlabItemTable(FFBlocks.DARK_SOLESTITE_SLAB.get()));

        dropSelf(FFBlocks.PRISTINE_SOLESTITE.get());
        dropSelf(FFBlocks.PRISTINE_SOLESTITE_STAIRS.get());
        add(FFBlocks.PRISTINE_SOLESTITE_SLAB.get(), createSlabItemTable(FFBlocks.PRISTINE_SOLESTITE_SLAB.get()));

        dropSelf(FFBlocks.SOLESTITE_TILES.get());
        dropSelf(FFBlocks.SOLESTITE_TILE_STAIRS.get());
        add(FFBlocks.SOLESTITE_TILE_SLAB.get(), createSlabItemTable(FFBlocks.SOLESTITE_TILE_SLAB.get()));
        dropSelf(FFBlocks.SOLESTITE_TILE_WALL.get());

        dropSelf(FFBlocks.PRISTINE_DARK_SOLESTITE.get());
        dropSelf(FFBlocks.PRISTINE_DARK_SOLESTITE_STAIRS.get());
        add(FFBlocks.PRISTINE_DARK_SOLESTITE_SLAB.get(), createSlabItemTable(FFBlocks.PRISTINE_DARK_SOLESTITE_SLAB.get()));

        dropSelf(FFBlocks.DARK_SOLESTITE_TILES.get());
        dropSelf(FFBlocks.DARK_SOLESTITE_TILE_STAIRS.get());
        add(FFBlocks.DARK_SOLESTITE_TILE_SLAB.get(), createSlabItemTable(FFBlocks.DARK_SOLESTITE_TILE_SLAB.get()));
        dropSelf(FFBlocks.DARK_SOLESTITE_TILE_WALL.get());

        dropSelf(FFBlocks.DARK_SOLESTITE_BRICKS.get());
        dropSelf(FFBlocks.DARK_SOLESTITE_BRICK_STAIRS.get());
        add(FFBlocks.DARK_SOLESTITE_BRICK_SLAB.get(), createSlabItemTable(FFBlocks.DARK_SOLESTITE_BRICK_SLAB.get()));

        dropSelf(FFBlocks.CHISELED_SOLESTITE.get());
        dropSelf(FFBlocks.SOLESTITE_PILLAR.get());
        dropSelf(FFBlocks.CHISELED_DARK_SOLESTITE.get());
        dropSelf(FFBlocks.DARK_SOLESTITE_PILLAR.get());

        add(FFBlocks.SOL_LANTERN.get(), (block) -> createSilkTouchDispatchTable(block, applyExplosionDecay(block, LootItem
                .lootTableItem(FFItems.SOLESTITE_CRYSTALS.get()).apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 3.0F)))
                .apply(ApplyBonusCount.addUniformBonusCount(registryLookup.getOrThrow(Enchantments.FORTUNE)))
                .apply(LimitCount.limitCount(IntRange.range(1, 5))))));

        add(FFBlocks.LUA_LANTERN.get(), (block) -> createSilkTouchDispatchTable(block, applyExplosionDecay(block, LootItem
                .lootTableItem(FFItems.SOLESTITE_CRYSTALS.get()).apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 3.0F)))
                .apply(ApplyBonusCount.addUniformBonusCount(registryLookup.getOrThrow(Enchantments.FORTUNE)))
                .apply(LimitCount.limitCount(IntRange.range(1, 5))))));

        dropSelf(FFBlocks.ILMENITE_SCAFFOLDING.get());

        dropSelf(FFBlocks.MUCKTUFF.get());
    }

    private void addDyedBlocks() {
        for (DyeColor colors : DyeColor.values()) {
            dropSelf(FFBlocks.getDyedRiverRocks(colors.getId()).get());
            dropSelf(FFBlocks.getDyedMucktuff(colors.getId()).get());
        }
    }

    public LootTable.Builder createIlmeniteOreDrops(Block block) {
        HolderLookup.RegistryLookup<Enchantment> registryLookup = registries.lookupOrThrow(Registries.ENCHANTMENT);
        return createSilkTouchDispatchTable(block, applyExplosionDecay(block, LootItem.lootTableItem(FFItems.RAW_ILMENITE.get())
                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 6.0F)))
                .apply(ApplyBonusCount.addOreBonusCount(registryLookup.getOrThrow(Enchantments.FORTUNE)))));
    }

    public LootTable.Builder createNormalMultifaceBlockDrops(Block block) {
        return LootTable.lootTable().withPool(LootPool.lootPool().add(applyExplosionDecay(block, ((LootItem.lootTableItem(block))
                .apply(Direction.values(), (direction) -> SetItemCountFunction.setCount(ConstantValue.exactly(1.0F), true)
                        .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(block)
                                .setProperties(net.minecraft.advancements.critereon.StatePropertiesPredicate.Builder.properties()
                                        .hasProperty(MultifaceBlock.getFaceProperty(direction), true)))))
                .apply(SetItemCountFunction.setCount(ConstantValue.exactly(-1.0F), true)))));
    }
}