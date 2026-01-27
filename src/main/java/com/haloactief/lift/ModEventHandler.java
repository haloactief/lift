package com.haloactief.lift;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MathHelper;
import net.minecraftforge.event.entity.living.LivingEvent.LivingJumpEvent;

public class ModEventHandler {
	@SubscribeEvent
	public void onLivingJump(LivingJumpEvent event) {
		EntityLivingBase e = event.entityLiving;
		
		if (e instanceof EntityPlayer) {
			int x = MathHelper.floor_double(e.posX);
			int y = MathHelper.floor_double(e.posY - e.yOffset - 0.01);
			int z = MathHelper.floor_double(e.posZ);
			Block b = e.worldObj.getBlock(x, y, z);
			
			if (b instanceof ModBlock) {
				((ModBlock) b).onPlayerJump(e.worldObj, x, y, z, (EntityPlayer) e);
			}
		}
	}
	
	@SubscribeEvent
	public void onPlayerTick(TickEvent.PlayerTickEvent event) {
		EntityPlayer player = event.player;
		boolean isSneaking = player.isSneaking();
		
		if(event.phase == TickEvent.Phase.START) {
			int x = MathHelper.floor_double(player.posX);
			int y = MathHelper.floor_double(player.posY - player.yOffset - 0.01);
			int z = MathHelper.floor_double(player.posZ);
			Block b = player.worldObj.getBlock(x, y, z);
			
			if (b instanceof ModBlock) {
				if (player.isSneaking() && player.ticksExisted % 5 == 0) {
					((ModBlock) b).onPlayerSneak(player.worldObj, x, y, z, player);
				}
			}
		}
	}
}
