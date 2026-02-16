package net.yirmiri.fishy_fiesta.event;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.LootTableLoadEvent;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

@EventBusSubscriber(modid = FishyFiesta.MOD_ID, bus = EventBusSubscriber.Bus.GAME)
public class FFBusEvents {

    @SubscribeEvent
    public static void modifyLootTables(LootTableLoadEvent event) {
        //move or smthing so we can use luck & pearl hook for treasure
//        if (event.getName().equals(ResourceLocation.withDefaultNamespace("gameplay/fishing/treasure"))) {
//            event.getTable().addPool(LootPool.lootPool()
//                    .setRolls(ConstantValue.exactly(1))
//                    .add(LootItem.lootTableItem(FFBlocks.MOSSY_CRATE.get()))
//                    .when(LootItemRandomChanceCondition.randomChance(0.8F)) //8%
//                    .build());
//        }
//
//        if (event.getName().equals(ResourceLocation.withDefaultNamespace("gameplay/fishing/treasure"))) {
//            event.getTable().addPool(LootPool.lootPool()
//                    .setRolls(ConstantValue.exactly(1))
//                    .add(LootItem.lootTableItem(FFBlocks.CHAINED_CRATE.get()))
//                    .when(LootItemRandomChanceCondition.randomChance(0.04F)) //4%
//                    .build());
//        }
    }
}
