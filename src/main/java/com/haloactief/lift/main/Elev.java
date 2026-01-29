package com.haloactief.lift.main;

import com.haloactief.lift.blocks.LiftBlock;
import com.haloactief.lift.lib.RefStrings;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;

@Mod(name = RefStrings.MODID, modid = RefStrings.MODID, version = RefStrings.VERSION)
public class Elev {
	
	public static Block lift_block;
	
	public static void initBlock() {
		lift_block = new LiftBlock(Material.rock).setBlockName("lift_block").setCreativeTab(CreativeTabs.tabBlock).setBlockTextureName(RefStrings.MODID + ":lift").setHardness(1.0f);
	}
	
	public static void registerBlock() {
		GameRegistry.registerBlock(lift_block, lift_block.getUnlocalizedName());
	}
	
	public static void registerRecipe() {
		GameRegistry.addRecipe(new ItemStack(Elev.lift_block, 2), new Object[] {"IGI", "GDG", "IGI", 'I', Items.iron_ingot, 'G', Items.gold_ingot, 'D', Items.diamond});
	}
	
	@EventHandler
	public void preInit(FMLPreInitializationEvent event) {
		ModEventHandler commonHandler = new ModEventHandler();
		FMLCommonHandler.instance().bus().register(commonHandler);
		MinecraftForge.EVENT_BUS.register(commonHandler);
	}
	
	@EventHandler
	public void init(FMLInitializationEvent event) {
		initBlock();
		registerBlock();
	}
	
	@EventHandler
	public void postInit(FMLPostInitializationEvent event) {
		registerRecipe();
	}
}
