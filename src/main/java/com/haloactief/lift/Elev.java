package com.haloactief.lift;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraftforge.common.MinecraftForge;

@Mod(name = Elev.NAME, modid = Elev.MODID, version = Elev.VERSION)
public class Elev {
	public static final String NAME = "Lift";
	public static final String MODID = "lift";
	public static final String VERSION = "1.0.0.0";
	
	public static Block elev_block;
	
	public static void initBlock() {
		elev_block = new ModBlock(Material.rock).setBlockName("lift_block").setCreativeTab(CreativeTabs.tabBlock).setBlockTextureName(MODID + ":lift");
	}
	
	public static void registerBlock() {
		GameRegistry.registerBlock(elev_block, elev_block.getUnlocalizedName());
	}
	
	@EventHandler
	public void preInit(FMLPreInitializationEvent event) {
		ModEventHandler commonHandler = new ModEventHandler();
		FMLCommonHandler.instance().bus().register(commonHandler);
		MinecraftForge.EVENT_BUS.register(commonHandler);
	}
	
	@EventHandler
	public void init(FMLInitializationEvent event) {
		Elev.initBlock();
		Elev.registerBlock();
		System.out.println("NO WAY DIRT >> " + Blocks.dirt.getUnlocalizedName());
	}
}
