package com.haloactief.main;

import com.haloactief.blocks.LiftBlock;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraftforge.event.entity.living.LivingEvent.LivingJumpEvent;
import net.minecraftforge.event.world.BlockEvent.HarvestDropsEvent;

public class ModEventHandler {
	@SubscribeEvent
	public void onLivingJump(LivingJumpEvent event) {
		EntityLivingBase e = event.entityLiving;
		
		if (e instanceof EntityPlayer) {
			int x = MathHelper.floor_double(e.posX);
			int y = MathHelper.floor_double(e.posY - e.yOffset - 0.01);
			int z = MathHelper.floor_double(e.posZ);
			Block b = e.worldObj.getBlock(x, y, z);
			
			if (b instanceof LiftBlock) {
				((LiftBlock) b).onPlayerJump(e.worldObj, x, y, z, (EntityPlayer) e);
			}
		}
	}
	
	@SubscribeEvent
	public void onPlayerTick(TickEvent.PlayerTickEvent event) {
		EntityPlayer player = event.player;
		
		if(event.phase == TickEvent.Phase.START) {
			int x = MathHelper.floor_double(player.posX);
			int y = MathHelper.floor_double(player.posY - player.yOffset - 0.01);
			int z = MathHelper.floor_double(player.posZ);
			Block b = player.worldObj.getBlock(x, y, z);
			
			if (b instanceof LiftBlock) {
				if (player.isSneaking() && player.ticksExisted % 5 == 0) {
					((LiftBlock) b).onPlayerSneak(player.worldObj, x, y, z, player);
				}
			}
		}
	}
}
