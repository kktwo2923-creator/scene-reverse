package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ey0 {
    public static final ey0 c;
    public static final ey0 d;
    public static final ey0 e;
    public static final ey0 f;
    public static final ey0 g;
    public static final /* synthetic */ ey0[] h;

    static {
        ey0 ey0Var = new ey0("DESTROYED", 0);
        c = ey0Var;
        ey0 ey0Var2 = new ey0("INITIALIZED", 1);
        d = ey0Var2;
        ey0 ey0Var3 = new ey0("CREATED", 2);
        e = ey0Var3;
        ey0 ey0Var4 = new ey0("STARTED", 3);
        f = ey0Var4;
        ey0 ey0Var5 = new ey0("RESUMED", 4);
        g = ey0Var5;
        h = new ey0[]{ey0Var, ey0Var2, ey0Var3, ey0Var4, ey0Var5};
    }

    public static ey0 valueOf(String str) {
        return (ey0) Enum.valueOf(ey0.class, str);
    }

    public static ey0[] values() {
        return (ey0[]) h.clone();
    }
}
