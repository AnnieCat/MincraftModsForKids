package com.anniecat.dyeableanimals;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DyeableAnimals.MODID)
public class ServerEvents {

    /** Right-click a dyeable animal with a dye to colour it. */
    @SubscribeEvent
    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        Entity target = event.getTarget();
        ItemStack stack = event.getItemStack();

        if (!(stack.getItem() instanceof DyeItem dyeItem) || !AnimalDyeData.isDyeable(target)) {
            return;
        }

        DyeColor newColor = dyeItem.getDyeColor();
        if (newColor == AnimalDyeData.getColor(target)) {
            return;
        }

        // Consume the interaction on both sides so no vanilla behaviour (or the off hand) also fires.
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.sidedSuccess(event.getLevel().isClientSide));

        if (event.getLevel().isClientSide) {
            return;
        }

        Player player = event.getEntity();
        AnimalDyeData.setColor(target, newColor);
        ModNetwork.syncToTracking(target);

        if (!player.getAbilities().instabuild) {
            stack.shrink(1);
        }

        target.level().playSound(null, target.blockPosition(), SoundEvents.DYE_USE,
                SoundSource.PLAYERS, 1.0F, 1.0F);
        player.swing(event.getHand() == InteractionHand.OFF_HAND
                ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND, true);
    }

    /** A dyed animal coming into view needs its colour sent to that player. */
    @SubscribeEvent
    public static void onStartTracking(PlayerEvent.StartTracking event) {
        if (event.getEntity() instanceof ServerPlayer player && AnimalDyeData.isDyeable(event.getTarget())) {
            ModNetwork.syncToPlayer(event.getTarget(), player);
        }
    }
}
