package com.omarea.vtools;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class SceneJNI {
    static {
        System.loadLibrary("native-lib");
    }

    public static final native HashMap<String, String> getVulkanDeviceInfoMap();

    public final native long getKernelPropLong(String str);
}
