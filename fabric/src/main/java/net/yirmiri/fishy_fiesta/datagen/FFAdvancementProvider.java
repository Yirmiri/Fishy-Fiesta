package net.yirmiri.fishy_fiesta.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancements.*;
import net.minecraft.advancements.critereon.ImpossibleTrigger;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.advancement.*;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class FFAdvancementProvider extends FabricAdvancementProvider {
    public FFAdvancementProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output, registryLookup);
    }

    @Override
    public void generateAdvancement(HolderLookup.Provider registryLookup, Consumer<AdvancementHolder> consumer) {
        AdvancementHolder root = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFItems.ICON_ITEM.get()),
                        Component.translatable("advancement.fishy_fiesta.root"),
                        Component.translatable("advancement.fishy_fiesta.root.desc"),
                        Optional.of(ResourceLocation.parse("fishy_fiesta:textures/block/cold_thermoslate.png")), AdvancementType.TASK,
                        false, false, false))
                .addCriterion("root", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.FISHING_ROD)))
                .requirements(AdvancementRequirements.anyOf(List.of("root")))
                .save(consumer, FishyFiesta.MOD_ID + ":root");

        AdvancementHolder obtain_ilmenite = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFItems.ILMENITE_INGOT.get()),
                        Component.translatable("advancement.fishy_fiesta.obtain_ilmenite"),
                        Component.translatable("advancement.fishy_fiesta.obtain_ilmenite.desc"),
                        Optional.empty(), AdvancementType.TASK,
                        true, true, false))
                .parent(root)
                .addCriterion("obtain_ilmenite", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.ILMENITE_INGOT.get()))
                .save(consumer, FishyFiesta.MOD_ID + ":obtain_ilmenite");

        AdvancementHolder obtain_ilmenite_boots = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFItems.ILMENITE_BOOTS.get()),
                        Component.translatable("advancement.fishy_fiesta.obtain_ilmenite_boots"),
                        Component.translatable("advancement.fishy_fiesta.obtain_ilmenite_boots.desc"),
                        Optional.empty(), AdvancementType.TASK,
                        true, true, false))
                .parent(obtain_ilmenite)
                .addCriterion("obtain_ilmenite_boots", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.ILMENITE_BOOTS.get()))
                .save(consumer, FishyFiesta.MOD_ID + ":obtain_ilmenite_boots");

        AdvancementHolder open_crate = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFBlocks.CRATE.get()),
                        Component.translatable("advancement.fishy_fiesta.open_crate"),
                        Component.translatable("advancement.fishy_fiesta.open_crate.desc"),
                        Optional.empty(), AdvancementType.TASK,
                        true, true, false))
                .parent(root)
                .addCriterion("open_crate", OpenCrateAdvancement.TriggerInstance.trigger())
                .save(consumer, FishyFiesta.MOD_ID + ":open_crate");

        AdvancementHolder obtain_steeltide_pickaxe = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFItems.STEELTIDE_PICKAXE.get()),
                        Component.translatable("advancement.fishy_fiesta.obtain_steeltide_pickaxe"),
                        Component.translatable("advancement.fishy_fiesta.obtain_steeltide_pickaxe.desc"),
                        Optional.empty(), AdvancementType.CHALLENGE,
                        true, true, false))
                .parent(open_crate)
                .addCriterion("obtain_steeltide_pickaxe", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.STEELTIDE_PICKAXE.get()))
                .save(consumer, FishyFiesta.MOD_ID + ":obtain_steeltide_pickaxe");

        AdvancementHolder hatch_roe = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFBlocks.SALMON_ROE.get()),
                        Component.translatable("advancement.fishy_fiesta.hatch_roe"),
                        Component.translatable("advancement.fishy_fiesta.hatch_roe.desc"),
                        Optional.empty(), AdvancementType.TASK,
                        true, true, false))
                .parent(root)
                .addCriterion("hatch_roe", RoeHatchAdvancement.TriggerInstance.trigger())
                .save(consumer, FishyFiesta.MOD_ID + ":hatch_roe");

        AdvancementHolder fill_ilmenite_bucket = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFItems.ILMENITE_WATER_BUCKET.get()),
                        Component.translatable("advancement.fishy_fiesta.fill_ilmenite_bucket"),
                        Component.translatable("advancement.fishy_fiesta.fill_ilmenite_bucket.desc"),
                        Optional.empty(), AdvancementType.TASK,
                        true, true, false))
                .parent(obtain_ilmenite)
                .addCriterion("fill_ilmenite_bucket", FillIlmeniteBucketAdvancement.TriggerInstance.trigger())
                .save(consumer, FishyFiesta.MOD_ID + ":fill_ilmenite_bucket");

        AdvancementHolder hatch_roe_sac = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFBlocks.SACABAMBASPIS_ROE.get()),
                        Component.translatable("advancement.fishy_fiesta.hatch_roe_sac"),
                        Component.translatable("advancement.fishy_fiesta.hatch_roe_sac.desc"),
                        Optional.empty(), AdvancementType.GOAL,
                        true, true, false))
                .parent(open_crate)
                .addCriterion("hatch_roe_sac", InventoryChangeTrigger.TriggerInstance.hasItems(FFBlocks.SACABAMBASPIS_ROE.get()))
                .save(consumer, FishyFiesta.MOD_ID + ":hatch_roe_sac");

        AdvancementHolder obtain_all_fish = Advancement.Builder.advancement() //TODO add fish here
                .display(new DisplayInfo(new ItemStack(FFItems.GOLDFISH.get()),
                        Component.translatable("advancement.fishy_fiesta.obtain_all_fish"),
                        Component.translatable("advancement.fishy_fiesta.obtain_all_fish.desc"),
                        Optional.empty(), AdvancementType.CHALLENGE,
                        true, true, false))
                .parent(hatch_roe_sac)
                .addCriterion("obtain_cod", InventoryChangeTrigger.TriggerInstance.hasItems(Items.COD))
                .addCriterion("obtain_salmon", InventoryChangeTrigger.TriggerInstance.hasItems(Items.SALMON))
                .addCriterion("obtain_tropical_fish", InventoryChangeTrigger.TriggerInstance.hasItems(Items.TROPICAL_FISH))
                .addCriterion("obtain_pufferfish", InventoryChangeTrigger.TriggerInstance.hasItems(Items.PUFFERFISH))
                .addCriterion("obtain_mackerel", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.MACKEREL.get()))
                .addCriterion("obtain_goldfish", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.GOLDFISH.get()))
                .addCriterion("obtain_bass", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.BASS.get()))
                .addCriterion("obtain_red_snapper", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.RED_SNAPPER.get()))
                .addCriterion("obtain_tetra", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.TETRA.get()))
                .addCriterion("obtain_sacabambaspis", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.SACABAMBASPIS.get()))
                .addCriterion("obtain_carbonfin", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.CARBONFIN.get()))
                .addCriterion("obtain_amefish", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.AMEFISH.get()))
                .addCriterion("obtain_carp", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.CARP.get()))
                .addCriterion("obtain_sandfish", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.SANDFISH.get()))
                .addCriterion("obtain_kindlefin", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.KINDLEFIN.get()))
                .addCriterion("obtain_anima_sola", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.ANIMA_SOLA.get()))
                .addCriterion("obtain_magmafin", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.MAGMAFIN.get()))
                .addCriterion("obtain_quartzfin", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.QUARTZFIN.get()))
                .addCriterion("obtain_bone_fish", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.BONE_FISH.get()))
                .addCriterion("obtain_silver_fish", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.SILVER_FISH.get()))
                .addCriterion("obtain_tilapia", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.TILAPIA.get()))
                .addCriterion("obtain_slimefish", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.SLIMEFISH.get()))
                .addCriterion("obtain_cumulonimbass", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.CUMULONIMBASS.get()))
                .addCriterion("obtain_stratuspawn", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.STRATUSPAWN.get()))
                .requirements(AdvancementRequirements.Strategy.AND)
                .save(consumer, FishyFiesta.MOD_ID + ":obtain_all_fish");

        AdvancementHolder apply_hook = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFItems.IRON_HOOK.get()),
                        Component.translatable("advancement.fishy_fiesta.apply_hook"),
                        Component.translatable("advancement.fishy_fiesta.apply_hook.desc"),
                        Optional.empty(), AdvancementType.TASK,
                        true, true, false))
                .parent(root)
                .addCriterion("apply_hook", ApplyHookAdvancement.TriggerInstance.trigger())
                .save(consumer, FishyFiesta.MOD_ID + ":apply_hook");

        AdvancementHolder double_fish = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFItems.STEELTIDE_HOOK.get()),
                        Component.translatable("advancement.fishy_fiesta.double_fish"),
                        Component.translatable("advancement.fishy_fiesta.double_fish.desc"),
                        Optional.empty(), AdvancementType.GOAL,
                        true, true, false))
                .parent(apply_hook)
                .addCriterion("double_fish", DoubleFishAdvancement.TriggerInstance.trigger())
                .save(consumer, FishyFiesta.MOD_ID + ":double_fish");

        AdvancementHolder apply_mold = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFItems.ANCHOR_MOLDING_TEMPLATE.get()),
                        Component.translatable("advancement.fishy_fiesta.apply_mold"),
                        Component.translatable("advancement.fishy_fiesta.apply_mold.desc"),
                        Optional.empty(), AdvancementType.TASK,
                        true, true, false))
                .parent(open_crate)
                .addCriterion("apply_mold", ApplyMoldAdvancement.TriggerInstance.trigger())
                .save(consumer, FishyFiesta.MOD_ID + ":apply_mold");

        AdvancementHolder interact_clam = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFBlocks.CLAM.get()),
                        Component.translatable("advancement.fishy_fiesta.interact_clam"),
                        Component.translatable("advancement.fishy_fiesta.interact_clam.desc"),
                        Optional.empty(), AdvancementType.TASK,
                        true, true, false))
                .parent(root)
                .addCriterion("interact_clam", InteractClamAdvancement.TriggerInstance.trigger())
                .save(consumer, FishyFiesta.MOD_ID + ":interact_clam");

        AdvancementHolder obtain_all_pearls = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFItems.ROSE_PEARL.get()),
                        Component.translatable("advancement.fishy_fiesta.obtain_all_pearls"),
                        Component.translatable("advancement.fishy_fiesta.obtain_all_pearls.desc"),
                        Optional.empty(), AdvancementType.CHALLENGE,
                        true, true, false))
                .parent(interact_clam)
                .addCriterion("obtain_silver_pearl", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.SILVER_PEARL.get()))
                .addCriterion("obtain_murky_pearl", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.MURKY_PEARL.get()))
                .addCriterion("obtain_rose_pearl", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.ROSE_PEARL.get()))
                .requirements(AdvancementRequirements.Strategy.AND)
                .save(consumer, FishyFiesta.MOD_ID + ":obtain_all_pearls");

        AdvancementHolder obtain_any_cloud = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFBlocks.CLOUD_BLOCK.get()),
                        Component.translatable("advancement.fishy_fiesta.obtain_any_cloud"),
                        Component.translatable("advancement.fishy_fiesta.obtain_any_cloud.desc"),
                        Optional.empty(), AdvancementType.TASK,
                        true, true, false))
                .parent(root)
                .addCriterion("obtain_cloud", InventoryChangeTrigger.TriggerInstance.hasItems(FFBlocks.CLOUD_BLOCK.get()))
                .addCriterion("obtain_rain_cloud", InventoryChangeTrigger.TriggerInstance.hasItems(FFBlocks.RAINY_CLOUD_BLOCK.get()))
                .addCriterion("obtain_storm_cloud", InventoryChangeTrigger.TriggerInstance.hasItems(FFBlocks.STORMY_CLOUD_BLOCK.get()))
                .requirements(AdvancementRequirements.Strategy.OR)
                .save(consumer, FishyFiesta.MOD_ID + ":obtain_any_cloud");

        AdvancementHolder lava_fishing = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFItems.OBSIDIAN_HOOK.get()),
                        Component.translatable("advancement.fishy_fiesta.lava_fishing"),
                        Component.translatable("advancement.fishy_fiesta.lava_fishing.desc"),
                        Optional.empty(), AdvancementType.GOAL,
                        true, true, false))
                .parent(apply_hook)
                .addCriterion("lava_fishing", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.OBSIDIAN_HOOK.get()))
                .save(consumer, FishyFiesta.MOD_ID + ":lava_fishing");

        AdvancementHolder map_in_a_bottle = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(Items.GLASS_BOTTLE),
                        Component.translatable("advancement.fishy_fiesta.map_in_a_bottle"),
                        Component.translatable("advancement.fishy_fiesta.map_in_a_bottle.desc"),
                        Optional.empty(), AdvancementType.TASK,
                        true, true, false))
                .parent(open_crate)
                .addCriterion("map_in_a_bottle", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance())) //todo
                .save(consumer, FishyFiesta.MOD_ID + ":map_in_a_bottle");

        AdvancementHolder scarlet_sea = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(Items.FILLED_MAP),
                        Component.translatable("advancement.fishy_fiesta.scarlet_sea"),
                        Component.translatable("advancement.fishy_fiesta.scarlet_sea.desc"),
                        Optional.empty(), AdvancementType.TASK,
                        true, true, false))
                .parent(map_in_a_bottle)
                .addCriterion("scarlet_sea", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance())) //todo
                .save(consumer, FishyFiesta.MOD_ID + ":scarlet_sea");

        AdvancementHolder feed_otter = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFItems.SEA_URCHIN_BUCKET.get()),
                        Component.translatable("advancement.fishy_fiesta.feed_otter"),
                        Component.translatable("advancement.fishy_fiesta.feed_otter.desc"),
                        Optional.empty(), AdvancementType.TASK,
                        true, true, false))
                .parent(scarlet_sea)
                .addCriterion("feed_otter", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance())) //todo
                .save(consumer, FishyFiesta.MOD_ID + ":feed_otter");

        AdvancementHolder ghost_reef = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFBlocks.GHOSTWEAVE.get()),
                        Component.translatable("advancement.fishy_fiesta.ghost_reef"),
                        Component.translatable("advancement.fishy_fiesta.ghost_reef.desc"),
                        Optional.empty(), AdvancementType.TASK,
                        true, true, false))
                .parent(map_in_a_bottle)
                .addCriterion("ghost_reef", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance())) //todo
                .save(consumer, FishyFiesta.MOD_ID + ":ghost_reef");

        AdvancementHolder novajelly = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFItems.NOVAJELLY.get()),
                        Component.translatable("advancement.fishy_fiesta.novajelly"),
                        Component.translatable("advancement.fishy_fiesta.novajelly.desc"),
                        Optional.empty(), AdvancementType.TASK,
                        true, true, false))
                .parent(ghost_reef)
                .addCriterion("novajelly", InventoryChangeTrigger.TriggerInstance.hasItems(FFItems.NOVAJELLY.get()))
                .save(consumer, FishyFiesta.MOD_ID + ":novajelly");

        AdvancementHolder novajelly_arrow = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFItems.NOVAJELLY_ARROW.get()),
                        Component.translatable("advancement.fishy_fiesta.novajelly_arrow"),
                        Component.translatable("advancement.fishy_fiesta.novajelly_arrow.desc"),
                        Optional.empty(), AdvancementType.TASK,
                        true, true, false))
                .parent(novajelly)
                .addCriterion("novajelly_arrow", NovajellyArrowAdvancement.TriggerInstance.trigger())
                .save(consumer, FishyFiesta.MOD_ID + ":novajelly_arrow");

        AdvancementHolder shocker_block = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFBlocks.SHOCKER.get()),
                        Component.translatable("advancement.fishy_fiesta.shocker_block"),
                        Component.translatable("advancement.fishy_fiesta.shocker_block.desc"),
                        Optional.empty(), AdvancementType.TASK,
                        true, true, false))
                .parent(novajelly)
                .addCriterion("shocker_block", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance())) //todo
                .save(consumer, FishyFiesta.MOD_ID + ":shocker_block");

        AdvancementHolder shock_5_different_entities = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFBlocks.SHOCKER.get()),
                        Component.translatable("advancement.fishy_fiesta.shock_5_different_entities"),
                        Component.translatable("advancement.fishy_fiesta.shock_5_different_entities.desc"),
                        Optional.empty(), AdvancementType.CHALLENGE,
                        true, true, true))
                .parent(shocker_block)
                .addCriterion("shock_5_different_entities", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance())) //todo
                .save(consumer, FishyFiesta.MOD_ID + ":shock_5_different_entities");

        AdvancementHolder follow_false_fish = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFBlocks.GHOSTWEAVE.get()),
                        Component.translatable("advancement.fishy_fiesta.follow_false_fish"),
                        Component.translatable("advancement.fishy_fiesta.follow_false_fish.desc"),
                        Optional.empty(), AdvancementType.TASK,
                        true, true, false))
                .parent(ghost_reef)
                .addCriterion("follow_false_fish", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance())) //todo
                .save(consumer, FishyFiesta.MOD_ID + ":follow_false_fish");

        AdvancementHolder encounter_leviathan = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFBlocks.GHOSTWEAVE.get()),
                        Component.translatable("advancement.fishy_fiesta.encounter_leviathan"),
                        Component.translatable("advancement.fishy_fiesta.encounter_leviathan.desc"),
                        Optional.empty(), AdvancementType.TASK,
                        true, true, true))
                .parent(follow_false_fish)
                .addCriterion("encounter_leviathan", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance())) //todo
                .save(consumer, FishyFiesta.MOD_ID + ":encounter_leviathan");

        AdvancementHolder ilmenite_golem = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFBlocks.ILMENITE_BLOCK.get()),
                        Component.translatable("advancement.fishy_fiesta.ilmenite_golem"),
                        Component.translatable("advancement.fishy_fiesta.ilmenite_golem.desc"),
                        Optional.empty(), AdvancementType.TASK,
                        true, true, false))
                .parent(obtain_ilmenite)
                .addCriterion("ilmenite_golem", IlmeniteGolemAdvancement.TriggerInstance.trigger()) //todo
                .save(consumer, FishyFiesta.MOD_ID + ":ilmenite_golem");

        AdvancementHolder open_rusty_crate = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFBlocks.RUSTY_CRATE.get()),
                        Component.translatable("advancement.fishy_fiesta.open_rusty_crate"),
                        Component.translatable("advancement.fishy_fiesta.open_rusty_crate.desc"),
                        Optional.empty(), AdvancementType.TASK,
                        true, true, false))
                .parent(lava_fishing)
                .addCriterion("open_rusty_crate", OpenRustyCrateAdvancement.TriggerInstance.trigger())
                .save(consumer, FishyFiesta.MOD_ID + ":open_rusty_crate");

        AdvancementHolder fish_plaque = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFBlocks.FISH_PLAQUE.get()),
                        Component.translatable("advancement.fishy_fiesta.fish_plaque"),
                        Component.translatable("advancement.fishy_fiesta.fish_plaque.desc"),
                        Optional.empty(), AdvancementType.TASK,
                        true, true, false))
                .parent(obtain_ilmenite)
                .addCriterion("fish_plaque", FishPlaqueAdvancement.TriggerInstance.trigger())
                .save(consumer, FishyFiesta.MOD_ID + ":fish_plaque");

        AdvancementHolder disturbance_rail = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(FFBlocks.DISTURBANCE_RAIL.get()),
                        Component.translatable("advancement.fishy_fiesta.disturbance_rail"),
                        Component.translatable("advancement.fishy_fiesta.disturbance_rail.desc"),
                        Optional.empty(), AdvancementType.TASK,
                        true, true, false))
                .parent(novajelly)
                .addCriterion("disturbance_rail", DisturbanceRailAdvancement.TriggerInstance.trigger())
                .save(consumer, FishyFiesta.MOD_ID + ":disturbance_rail");
    }
}