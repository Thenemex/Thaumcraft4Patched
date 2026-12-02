package thaumcraft4patched.asm;

import net.minecraft.launchwrapper.IClassTransformer;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;

import static thaumcraft4patched.Thaumcraft4Patched.logger;
import static thaumcraft4patched.asm.ASMUtils.readClass;
import static thaumcraft4patched.asm.ASMUtils.writeClass;

public class IECrusherDoubleChestTransformer implements IClassTransformer {

    private static final String TARGET = "blusunrize.immersiveengineering.common.blocks.metal.TileEntityCrusher";

    @Override
    public byte[] transform(String name, String transformedName, byte[] basicClass) {
        if (basicClass == null || (!TARGET.equals(name) && !TARGET.equals(transformedName))) {
            return basicClass;
        }

        ClassNode node = readClass(basicClass);
        MethodNode target = null;
        TypeInsnNode cast = null;
        int matches = 0;
        for (MethodNode method : node.methods) {
            if (!"outputItems".equals(method.name) || !"(Ljava/util/List;)V".equals(method.desc)) {
                continue;
            }
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if (!(instruction instanceof MethodInsnNode)) {
                    continue;
                }
                MethodInsnNode call = (MethodInsnNode) instruction;
                if (call.getOpcode() != Opcodes.INVOKESTATIC
                        || !"blusunrize/immersiveengineering/common/util/Utils".equals(call.owner)
                        || !"insertStackIntoInventory".equals(call.name)
                        || !"(Lnet/minecraft/inventory/IInventory;Lnet/minecraft/item/ItemStack;I)Lnet/minecraft/item/ItemStack;".equals(call.desc)) {
                    continue;
                }
                AbstractInsnNode previous = ASMUtils.previousRealInstruction(call);
                for (int i = 0; i < 12 && previous != null && previous.getOpcode() != Opcodes.CHECKCAST; i++) {
                    previous = ASMUtils.previousRealInstruction(previous);
                }
                if (previous instanceof TypeInsnNode && previous.getOpcode() == Opcodes.CHECKCAST
                        && "net/minecraft/inventory/IInventory".equals(((TypeInsnNode) previous).desc)) {
                    target = method;
                    cast = (TypeInsnNode) previous;
                    matches++;
                }
            }
        }
        if (matches != 1) {
            logger.error("Could not identify the Immersive Engineering Crusher inventory insertion call.");
            return basicClass;
        }

        target.instructions.insert(cast, new MethodInsnNode(Opcodes.INVOKESTATIC,
                "thaumcraft4patched/model/patch/IECrusherDoubleChestPatch", "expandChest",
                "(Lnet/minecraft/inventory/IInventory;)Lnet/minecraft/inventory/IInventory;", false));
        logger.info("Patched Immersive Engineering Crusher double chest output.");
        return writeClass(node);
    }
}
