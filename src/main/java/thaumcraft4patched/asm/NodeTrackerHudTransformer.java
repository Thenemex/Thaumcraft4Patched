package thaumcraft4patched.asm;

import net.minecraft.launchwrapper.IClassTransformer;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

import static thaumcraft4patched.Thaumcraft4Patched.logger;
import static thaumcraft4patched.asm.ASMUtils.readClass;
import static thaumcraft4patched.asm.ASMUtils.writeClass;

public class NodeTrackerHudTransformer implements IClassTransformer {

    private static final String TARGET = "com.dyonovan.tcnodetracker.gui.GuiPointer";
    private static final String ELEMENT =
            "net/minecraftforge/client/event/RenderGameOverlayEvent$ElementType";

    @Override
    public byte[] transform(String name, String transformedName, byte[] basicClass) {
        if (basicClass == null || (!TARGET.equals(name) && !TARGET.equals(transformedName))) {
            return basicClass;
        }

        ClassNode node = readClass(basicClass);
        MethodNode target = null;
        FieldInsnNode match = null;
        int matches = 0;

        for (MethodNode method : node.methods) {
            if (!"onRender".equals(method.name)
                    || !"(Lnet/minecraftforge/client/event/RenderGameOverlayEvent;)V".equals(method.desc)) {
                continue;
            }

            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if (!(instruction instanceof FieldInsnNode)) {
                    continue;
                }
                FieldInsnNode field = (FieldInsnNode) instruction;
                if (field.getOpcode() == Opcodes.GETSTATIC
                        && ELEMENT.equals(field.owner)
                        && "EXPERIENCE".equals(field.name)
                        && ("L" + ELEMENT + ";").equals(field.desc)) {
                    target = method;
                    match = field;
                    matches++;
                }
            }
        }

        if (matches != 1) {
            logger.error("Could not identify the Node Tracker HUD event check; leaving it unchanged.");
            return basicClass;
        }

        target.instructions.set(match, new MethodInsnNode(Opcodes.INVOKESTATIC,
                "thaumcraft4patched/model/patch/NodeTrackerHudPatch",
                "getRenderEvent", "()L" + ELEMENT + ";", false));
        logger.info("Patched Node Tracker HUD render event.");
        return writeClass(node);
    }
}
