package a;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract class sn1 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f552a;
    public static final long b;
    public static final int c;
    public static final int d;
    public static final long e;
    public static final r41 f;
    public static final fc0 g;
    public static final fc0 h;

    static {
        String str;
        int i = zm1.f773a;
        try {
            str = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "DefaultDispatcher";
        }
        f552a = str;
        b = q30.F1("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i2 = zm1.f773a;
        if (i2 < 2) {
            i2 = 2;
        }
        c = q30.G1("kotlinx.coroutines.scheduler.core.pool.size", i2, 1, 0, 8);
        d = q30.G1("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        e = TimeUnit.SECONDS.toNanos(q30.F1("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f = r41.E;
        g = new fc0(0);
        h = new fc0(1);
    }
}
