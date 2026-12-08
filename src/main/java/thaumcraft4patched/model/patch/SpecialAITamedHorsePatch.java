package thaumcraft4patched.model.patch;

import cpw.mods.fml.common.eventhandler.EventPriority;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAITasks.EntityAITaskEntry;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraftforge.event.entity.living.LivingEvent.LivingUpdateEvent;
import net.minecraftforge.event.entity.living.LivingSetAttackTargetEvent;
import thaumcraft4patched.config.Config;

public final class SpecialAITamedHorsePatch {

    private static final String ATTACK_TASK =
            "toast.specialAI.ai.EntityAIAttackOnCollidePassive";

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onTarget(LivingSetAttackTargetEvent event) {
        if (event.target != null && shouldProtect(event.entityLiving)) {
            clearCombat((EntityHorse) event.entityLiving);
        }
    }

    @SubscribeEvent
    public void onUpdate(LivingUpdateEvent event) {
        if (shouldProtect(event.entityLiving)) {
            clearCombat((EntityHorse) event.entityLiving);
        }
    }

    private static boolean shouldProtect(EntityLivingBase entity) {
        if (!Config.saiEnabled || !Config.specialAITamedHorsePatchEnabled
                || entity.worldObj.isRemote || !(entity instanceof EntityHorse)) {
            return false;
        }

        EntityHorse horse = (EntityHorse) entity;
        if (!horse.isTame()) {
            return false;
        }

        for (Object value : horse.tasks.taskEntries) {
            EntityAITaskEntry entry = (EntityAITaskEntry) value;
            if (ATTACK_TASK.equals(entry.action.getClass().getName())) {
                return true;
            }
        }
        return false;
    }

    private static void clearCombat(EntityHorse horse) {
        if (horse.getAttackTarget() != null) {
            horse.setAttackTarget(null);
            horse.getNavigator().clearPathEntity();
        }
        if (horse.getAITarget() != null) {
            horse.setRevengeTarget(null);
        }
    }
}
