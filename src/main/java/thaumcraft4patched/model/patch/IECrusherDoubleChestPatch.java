package thaumcraft4patched.model.patch;

import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.inventory.IInventory;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.world.World;
import thaumcraft4patched.config.Config;

public final class IECrusherDoubleChestPatch {

    private IECrusherDoubleChestPatch() {}

    public static IInventory expandChest(IInventory inventory) {
        if (!Config.ieEnabled || !Config.crusherDoubleChestOutputPatchEnabled
                || !(inventory instanceof TileEntityChest)) {
            return inventory;
        }

        TileEntityChest chest = (TileEntityChest) inventory;
        World world = chest.getWorldObj();
        if (world == null) {
            return inventory;
        }
        Block block = world.getBlock(chest.xCoord, chest.yCoord, chest.zCoord);
        if (!(block instanceof BlockChest)) {
            return inventory;
        }
        IInventory combined = ((BlockChest) block).func_149951_m(world, chest.xCoord, chest.yCoord, chest.zCoord);
        return combined != null ? combined : inventory;
    }
}
