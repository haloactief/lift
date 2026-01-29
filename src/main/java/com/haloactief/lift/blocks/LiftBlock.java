package com.haloactief.lift.blocks;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class LiftBlock extends Block {
	
	public LiftBlock(Material material) {
		super(material);
		this.setHardness(1.0f);
		this.setResistance(5.0f);
	}
	
	public void onPlayerJump(World world, int x, int y, int z, EntityPlayer player) {
		if(world.isRemote) {
			return;
		}
		
		for (int i = y + 1; i < world.getHeight(); i++) {
			Block block = world.getBlock(x, i, z);
			if (block instanceof LiftBlock) {
				player.setPositionAndUpdate(x + 0.5, i + 1, z + 0.5);
				break;
			}
			
			if(!block.isAir(world, x, i, z)) {
				break;
			}
		}
	}
	
	public void onPlayerSneak(World world, int x, int y, int z, EntityPlayer player) {
		if(world.isRemote)
			return;
		
		for (int i = y - 1; i != -1; i--) {
			Block block = world.getBlock(x, i, z);
			if (block instanceof LiftBlock) {
				player.setPositionAndUpdate(x + 0.5, i + 1, z + 0.5);
				break;
			}
			
			if(!block.isAir(world, x, i, z)) {
				break;
			}
		}
	}
	
	@Override
	public boolean canHarvestBlock(EntityPlayer player, int metadata) {
		return true;
	}
	
	@Override
	public boolean isToolEffective(String type, int metadata) {
		return true;
	}
	
//	nuh
//	@Override
//	public void onBlockHarvested(World world, int x, int y, int z, int meta, EntityPlayer player) {
//		
//		if(!player.capabilities.isCreativeMode) {
//			harvesters.set(player);
//			this.dropBlockAsItem(world, x, y, z, meta, 0);
//			harvesters.set(null);
//		}
//	}
}
