package com.haloactief.recipes;

import com.haloactief.blocks.ModBlocks;

import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public class ModRecipes {
	public static void registerRecipe() {
		GameRegistry.addRecipe(new ItemStack(ModBlocks.lift_block, 2), new Object[] {"IGI", "GDG", "IGI", 'I', Items.iron_ingot, 'G', Items.gold_ingot, 'D', Items.diamond});
	}
}
