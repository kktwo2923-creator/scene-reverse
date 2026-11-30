package a;

/* loaded from: classes.dex */
public final class hq extends xk1 {
    public static volatile hq F;
    public final r40 E = new r40();

    public static hq X1() {
        if (F != null) {
            return F;
        }
        synchronized (hq.class) {
            try {
                if (F == null) {
                    F = new hq();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return F;
    }
}
