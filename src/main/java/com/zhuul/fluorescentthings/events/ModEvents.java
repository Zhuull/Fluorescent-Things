package com.zhuul.fluorescentthings.events;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.items.tools.HammerItem;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;

import java.util.HashSet;
import java.util.Set;

@EventBusSubscriber(modid = FluorescentThings.MOD_ID) //, bus = EventBusSubscriber.Bus.GAME)
public class ModEvents {
    private static final Set<BlockPos> HARVESTED_BLOCKS = new HashSet<>();

    // Done with the help of https://github.com/CoFH/CoFHCore/blob/1.19.x/src/main/java/cofh/core/event/AreaEffectEvents.java
    // Don't be a jerk License
    @SubscribeEvent
    public static void onHammerUsage(BlockEvent.BreakEvent e) {
        Player p = e.getPlayer();
        ItemStack mainHandItem = p.getMainHandItem();

        if (mainHandItem.getItem() instanceof HammerItem hammer && p instanceof ServerPlayer serverPlayer) {
            BlockPos initialPos = e.getPos();
            if (HARVESTED_BLOCKS.contains(initialPos)) {
                return;
            }

            for (BlockPos pos : HammerItem.getBlocksToMine(hammer.getRange(), initialPos, serverPlayer)) {
                // ignore intialPos as it has alreeady been destroyed and ignore blocks that are not correct for this tool.
                // eg : we should absolutly not destroyed a bedrock block that is next to the initali block
                if (pos == initialPos || !hammer.isCorrectToolForDrops(mainHandItem, e.getLevel().getBlockState(pos))) {
                    continue;
                }

                //NOTES : destroyBlock() method will trigger this event and so this onHammerUsage method
                // So to avoid recursive loop, we used HARVESTED_BLOCKS list and add the blocks we are currently destroying to it
                // that way, even if the event is triggered we will stop propagation thanks to the first "if" statement above
                // Once the block is effectively destroyed, we can remove it from the list and go on
                HARVESTED_BLOCKS.add(pos);
                serverPlayer.gameMode.destroyBlock(pos);
                HARVESTED_BLOCKS.remove(pos);
            }
        }
    }

}
