package com.haloactief.lift.main;

import com.haloactief.lift.blocks.LiftBlock;
import com.haloactief.lift.items.Banana;
import com.haloactief.lift.lib.RefStrings;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Loader;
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
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;

@Mod(name = RefStrings.MODID, modid = RefStrings.MODID, version = RefStrings.VERSION, dependencies = "after:hbm")
public class Elev {
	
	public static Block lift_block;
	public static Item banana;
	public static Item hbm_ingot_steel;
	public static Item hbm_circuit;
	public static ItemStack hbm_analog_circuit;
	public static ItemStack hbm_microchip;
	
	public static void initBlocks() {
		lift_block = new LiftBlock(Material.rock).setBlockName("lift_block").setCreativeTab(CreativeTabs.tabBlock).setBlockTextureName(RefStrings.MODID + ":lift");
	}
	
	public static void initItems() {
		banana = new Banana(4, 0, true).setUnlocalizedName("banana").setCreativeTab(CreativeTabs.tabFood).setTextureName(RefStrings.MODID + ":banana");
	}
	
	public static void registerBlocks() {
		GameRegistry.registerBlock(lift_block, lift_block.getUnlocalizedName());
	}
	
	public static void registerItems() {
		GameRegistry.registerItem(banana, banana.getUnlocalizedName());
	}
	
	public static void registerRecipes() {
		if (Loader.isModLoaded("hbm") && hbm_ingot_steel != null && hbm_circuit != null && hbm_analog_circuit != null && hbm_microchip != null) {
			GameRegistry.addRecipe(new ItemStack(Elev.lift_block, 2), new Object[] {"ISI", "GDG", "ISI", 'I', Items.iron_ingot, 'G', hbm_analog_circuit, 'D', hbm_microchip, 'S', hbm_ingot_steel});
			GameRegistry.addRecipe(new ItemStack(Elev.banana, 1), new Object[] {" YI", "YIY", "IY ", 'I', hbm_ingot_steel, 'Y', new ItemStack(Items.dye, 1, 11)});
		} else {			
			GameRegistry.addRecipe(new ItemStack(Elev.lift_block, 2), new Object[] {"IGI", "GDG", "IGI", 'I', Items.iron_ingot, 'G', Items.gold_ingot, 'D', Items.diamond});
			GameRegistry.addRecipe(new ItemStack(Elev.banana, 1), new Object[] {" YI", "YIY", "IY ", 'I', Items.iron_ingot, 'Y', new ItemStack(Items.dye, 1, 11)});
		}
	}
	
	public static ItemStack getHbmCircuit(String name) {
		if (hbm_circuit != null) {			
			for (int i = 0; i < 20; i++) {
				ItemStack stack = new ItemStack(hbm_circuit, 1, i);
				if (stack != null && stack.getUnlocalizedName().contains(name)) {
					return stack;
				}
			}
		}
		return null;
	}
	
	public static void getHbmItems() {
		System.out.println("HBM Detected");
		hbm_ingot_steel = GameRegistry.findItem("hbm", "item.ingot_steel");
		hbm_circuit = GameRegistry.findItem("hbm", "item.circuit");
		
		hbm_analog_circuit = getHbmCircuit("circuit.analog");
		hbm_microchip = getHbmCircuit("circuit.chip");
	}
	
	@EventHandler
	public void preInit(FMLPreInitializationEvent event) {
		ModEventHandler commonHandler = new ModEventHandler();
		FMLCommonHandler.instance().bus().register(commonHandler);
		MinecraftForge.EVENT_BUS.register(commonHandler);
	}
	
	@EventHandler
	public void init(FMLInitializationEvent event) {
		initBlocks();
		initItems();
		registerBlocks();
		registerItems();
	}
	
	@EventHandler
	public void postInit(FMLPostInitializationEvent event) {
		if (Loader.isModLoaded("hbm")) {			
			getHbmItems();
		}
		registerRecipes();
	}
}
