package com.oakmods.oakssurvival;

import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ViewportEvent;

@EventBusSubscriber(value = Dist.CLIENT)
public class BetterThirdPerson {

    private static float cameraYaw = 0f;
    private static float cameraPitch = 15f;

    @SubscribeEvent
    public static void onCameraAngles(ViewportEvent.ComputeCameraAngles event) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;

        if (player == null) return;

        // Force back-facing third person only
        mc.options.setCameraType(CameraType.THIRD_PERSON_BACK);

        // Free orbit camera (camera rotation ≠ player rotation)
        cameraYaw += mc.mouseHandler.getXVelocity() * 0.15f;
        cameraPitch -= mc.mouseHandler.getYVelocity() * 0.15f;
        cameraPitch = Math.clamp(cameraPitch, -60f, 60f);

        event.setYaw(cameraYaw);
        event.setPitch(cameraPitch);
    }
}
