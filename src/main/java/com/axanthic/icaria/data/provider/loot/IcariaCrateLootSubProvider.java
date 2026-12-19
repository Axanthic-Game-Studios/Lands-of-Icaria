package com.axanthic.icaria.data.provider.loot;

import com.axanthic.icaria.annotation.MethodsReturnNonnullByDefault;
import com.axanthic.icaria.annotation.ParametersAreNonnullByDefault;
import com.axanthic.icaria.common.ids.IcariaLootTableIds;
import com.axanthic.icaria.common.registry.IcariaItems;

import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault

public record IcariaCrateLootSubProvider(Context context) implements LootTableSubProvider {

	@Override
	public void run() {
		this.context().accept(IcariaLootTableIds.ANTHRACITE_CRATE, LootTable.lootTable()
			.withPool(LootPool.lootPool()
				.add(LootItem.lootTableItem(IcariaItems.ANTHRACITE.get()).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(14))))
			)
		);

		this.context().accept(IcariaLootTableIds.EMPTY_CRATE, LootTable.lootTable());

		this.context().accept(IcariaLootTableIds.FRUIT_CRATE, LootTable.lootTable()
			.withPool(LootPool.lootPool()
				.add(LootItem.lootTableItem(Items.APPLE))
				.add(LootItem.lootTableItem(Items.COCOA_BEANS))
				.add(LootItem.lootTableItem(Items.GOLDEN_APPLE))
				.add(LootItem.lootTableItem(IcariaItems.VINEBERRIES.get()))
				.add(LootItem.lootTableItem(IcariaItems.STRAWBERRIES.get()).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(3))))
				.add(LootItem.lootTableItem(IcariaItems.PHYSALIS.get()).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2))))
			)
		);

		this.context().accept(IcariaLootTableIds.GRAINEL_CRATE, LootTable.lootTable()
			.withPool(LootPool.lootPool()
				.add(LootItem.lootTableItem(IcariaItems.GRAINEL.get()))
			)
		);

		this.context().accept(IcariaLootTableIds.LIGNITE_CRATE, LootTable.lootTable()
			.withPool(LootPool.lootPool()
				.add(LootItem.lootTableItem(IcariaItems.LIGNITE.get()).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(14))))
			)
		);

		this.context().accept(IcariaLootTableIds.LOAM_CRATE, LootTable.lootTable()
			.withPool(LootPool.lootPool()
				.add(LootItem.lootTableItem(IcariaItems.LOAM_LUMP.get()).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(14))))
			)
		);

		this.context().accept(IcariaLootTableIds.NETHER_WART_CRATE, LootTable.lootTable()
			.withPool(LootPool.lootPool()
				.add(LootItem.lootTableItem(Items.NETHER_WART).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(35))))
			)
		);

		this.context().accept(IcariaLootTableIds.ORICHALCUM_CRATE, LootTable.lootTable()
			.withPool(LootPool.lootPool()
				.add(LootItem.lootTableItem(IcariaItems.ORICHALCUM_NUGGET.get()).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(12))))
			)
		);

		this.context().accept(IcariaLootTableIds.ROT_CRATE, LootTable.lootTable());

		this.context().accept(IcariaLootTableIds.ROTTEN_FRUIT_CRATE, LootTable.lootTable());

		this.context().accept(IcariaLootTableIds.SILKSAND_CRATE, LootTable.lootTable()
			.withPool(LootPool.lootPool()
				.add(LootItem.lootTableItem(IcariaItems.SILKSAND.get()))
			)
		);

		this.context().accept(IcariaLootTableIds.SPELT_CRATE, LootTable.lootTable()
			.withPool(LootPool.lootPool()
				.add(LootItem.lootTableItem(IcariaItems.SPELT.get()).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2))))
			)
		);

		this.context().accept(IcariaLootTableIds.VEGETABLE_CRATE, LootTable.lootTable()
			.withPool(LootPool.lootPool()
				.add(LootItem.lootTableItem(Items.CARROT).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(4))))
				.add(LootItem.lootTableItem(Items.POTATO).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2))))
				.add(LootItem.lootTableItem(IcariaItems.VINE_SPROUT.get()).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(3))))
			)
		);

		this.context().accept(IcariaLootTableIds.VINE_REED_CRATE, LootTable.lootTable()
			.withPool(LootPool.lootPool()
				.add(LootItem.lootTableItem(IcariaItems.VINE_REED.get()).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(3))))
			)
		);
	}
}
