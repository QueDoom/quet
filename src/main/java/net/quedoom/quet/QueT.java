package net.quedoom.quet;

import net.fabricmc.api.ModInitializer;

import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.quedoom.quet.api.LoadedMods;
import net.quedoom.quet.init.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class QueT implements ModInitializer {
	public static final String MOD_ID = "quet";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LoadedMods.set();
	}

}
