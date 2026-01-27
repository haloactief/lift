package com.haloactief.blocks;

import com.haloactief.lib.RefStrings;

import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;

public class ModBlocks {
	public static Block lift_block;
	
	public static void mainRegistry() {
		initBlock();
		registerBlock();
	}
	
	public static void initBlock() {
		lift_block = new LiftBlock(Material.rock).setBlockName("lift_block").setCreativeTab(CreativeTabs.tabBlock).setBlockTextureName(RefStrings.MODID + ":lift");
	}
	
	public static void registerBlock() {
		GameRegistry.registerBlock(lift_block, lift_block.getUnlocalizedName());
	}
}
