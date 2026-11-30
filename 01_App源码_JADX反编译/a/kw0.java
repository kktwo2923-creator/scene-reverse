package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class kw0 {
    public static final kw0 c;
    public static final kw0 d;
    public static final kw0 e;
    public static final kw0 f;
    public static final kw0 g;
    public static final kw0 h;
    public static final /* synthetic */ kw0[] i;

    static {
        kw0 kw0Var = new kw0("EMPTY_ARRAY", 0);
        c = kw0Var;
        kw0 kw0Var2 = new kw0("NONEMPTY_ARRAY", 1);
        d = kw0Var2;
        kw0 kw0Var3 = new kw0("EMPTY_OBJECT", 2);
        e = kw0Var3;
        kw0 kw0Var4 = new kw0("DANGLING_KEY", 3);
        f = kw0Var4;
        kw0 kw0Var5 = new kw0("NONEMPTY_OBJECT", 4);
        g = kw0Var5;
        kw0 kw0Var6 = new kw0("NULL", 5);
        h = kw0Var6;
        i = new kw0[]{kw0Var, kw0Var2, kw0Var3, kw0Var4, kw0Var5, kw0Var6};
    }

    public static kw0 valueOf(String str) {
        return (kw0) Enum.valueOf(kw0.class, str);
    }

    public static kw0[] values() {
        return (kw0[]) i.clone();
    }
}
