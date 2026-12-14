package com.elfmcys.ysm.client.compat;

import dev.tr7zw.firstperson.api.FirstPersonAPI;
import dev.tr7zw.firstperson.api.PlayerOffsetHandler;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.fml.loading.LoadingModList;

public class FirstPersonCompat {
    private static final String LEGACY_MOD_ID = "firstpersonmod";
    private static final String MOD_ID = "firstperson";

    private static final float EXTRA_Y =
        Float.parseFloat(System.getProperty("ysm.fpm.extraY", "-0.35"));
    private static final float EXTRA_Z =
        Float.parseFloat(System.getProperty("ysm.fpm.extraZ", "0"));

    private static volatile float HEAD_POS;
    private static boolean INSTALLED;

    public static void init() {
        INSTALLED = LoadingModList.get().getModFileById(MOD_ID) != null
            || LoadingModList.get().getModFileById(LEGACY_MOD_ID) != null;
        if (INSTALLED) {
            registerOffset();
            setHeadPos(24);
        }
    }

    public static boolean isInstalled() {
        return INSTALLED;
    }

    private static void registerOffset() {
        FirstPersonAPI.registerPlayerHandler((PlayerOffsetHandler) (entity, delta, original, current)
            -> new Vec3(current.x(), 1.5f - HEAD_POS + EXTRA_Y, current.z() + EXTRA_Z));
    }

    public static boolean isRenderingPlayer() {
        return INSTALLED && FirstPersonAPI.isRenderingPlayer();
    }

    public static boolean shouldHideHead() {
        return isRenderingPlayer();
    }

    public static void setHeadPos(float headPos) {
        HEAD_POS = headPos / 16f;
    }

    public static boolean isEnabled() {
        return FirstPersonAPI.isEnabled();
    }
}
