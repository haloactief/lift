package com.haloactief.main;

import com.haloactief.blocks.ModBlocks;
import com.haloactief.lib.RefStrings;
import com.haloactief.recipes.ModRecipes;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.common.MinecraftForge;

@Mod(name = RefStrings.MODID, modid = RefStrings.MODID, version = RefStrings.VERSION, dependencies = "after:hbm")
public class Elev {
	@EventHandler
	public void preInit(FMLPreInitializationEvent event) {
		ModEventHandler commonHandler = new ModEventHandler();
		FMLCommonHandler.instance().bus().register(commonHandler);
		MinecraftForge.EVENT_BUS.register(commonHandler);
	}
	
	@EventHandler
	public void init(FMLInitializationEvent event) {
		ModBlocks.mainRegistry();
	}
	
	@EventHandler
	public void postInit(FMLPostInitializationEvent event) {
		ModRecipes.registerRecipe();
	}
}
