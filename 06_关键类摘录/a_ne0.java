package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ne0 {
    public static final ne0 c;
    public static final ne0 d;
    public static final ne0 e;
    public static final ne0 f;
    public static final ne0 g;
    public static final ne0 h;
    public static final ne0 i;
    public static final ne0 j;
    public static final ne0 k;
    public static final ne0 l;
    public static final ne0 m;
    public static final ne0 n;
    public static final ne0 o;
    public static final ne0 p;
    public static final ne0 q;
    public static final ne0 r;
    public static final ne0 s;
    public static final ne0 t;
    public static final ne0 u;
    public static final ne0 v;
    public static final ne0 w;
    public static final ne0 x;
    public static final /* synthetic */ ne0[] y;

    static {
        ne0 ne0Var = new ne0("POWER_CONNECTED", 0);
        c = ne0Var;
        ne0 ne0Var2 = new ne0("POWER_DISCONNECTED", 1);
        d = ne0Var2;
        ne0 ne0Var3 = new ne0("BATTERY_LOW", 2);
        e = ne0Var3;
        ne0 ne0Var4 = new ne0("BATTERY_CAPACITY_CHANGED", 3);
        f = ne0Var4;
        ne0 ne0Var5 = new ne0("BATTERY_CHANGED", 4);
        g = ne0Var5;
        ne0 ne0Var6 = new ne0("BATTERY_FULL", 5);
        h = ne0Var6;
        ne0 ne0Var7 = new ne0("CHARGE_CONFIG_CHANGED", 6);
        i = ne0Var7;
        ne0 ne0Var8 = new ne0("SCREEN_ON", 7);
        j = ne0Var8;
        ne0 ne0Var9 = new ne0("SCREEN_OFF", 8);
        k = ne0Var9;
        ne0 ne0Var10 = new ne0("APP_SWITCH", 9);
        l = ne0Var10;
        ne0 ne0Var11 = new ne0("BOOT_COMPLETED", 10);
        m = ne0Var11;
        ne0 ne0Var12 = new ne0("TIMER", 11);
        n = ne0Var12;
        ne0 ne0Var13 = new ne0("ACCESSIBILITY_SERVICE", 12);
        o = ne0Var13;
        ne0 ne0Var14 = new ne0("SERVICE_DEBUG", 13);
        p = ne0Var14;
        ne0 ne0Var15 = new ne0("SERVICE_UPDATE", 14);
        q = ne0Var15;
        ne0 ne0Var16 = new ne0("STATE_RESUME", 15);
        r = ne0Var16;
        ne0 ne0Var17 = new ne0("SCENE_MODE_ACTION", 16);
        s = ne0Var17;
        ne0 ne0Var18 = new ne0("SCENE_NOTIFY_UPDATE", 17);
        t = ne0Var18;
        ne0 ne0Var19 = new ne0("SCENE_CONFIG", 18);
        u = ne0Var19;
        ne0 ne0Var20 = new ne0("SCENE_APP_CONFIG", 19);
        v = ne0Var20;
        ne0 ne0Var21 = new ne0("DAEMON_FRAME_TIME", 20);
        w = ne0Var21;
        ne0 ne0Var22 = new ne0("DAEMON_FAS_STAT", 21);
        x = ne0Var22;
        y = new ne0[]{ne0Var, ne0Var2, ne0Var3, ne0Var4, ne0Var5, ne0Var6, ne0Var7, ne0Var8, ne0Var9, ne0Var10, ne0Var11, ne0Var12, ne0Var13, ne0Var14, ne0Var15, ne0Var16, ne0Var17, ne0Var18, ne0Var19, ne0Var20, ne0Var21, ne0Var22, new ne0("DAEMON_SCENE_NOTIFY", 22)};
    }

    public static ne0 valueOf(String str) {
        return (ne0) Enum.valueOf(ne0.class, str);
    }

    public static ne0[] values() {
        return (ne0[]) y.clone();
    }
}
