package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class en0 {
    public static final en0 c;
    public static final en0 d;
    public static final en0 e;
    public static final en0 f;
    public static final en0 g;
    public static final /* synthetic */ en0[] h;

    static {
        en0 en0Var = new en0("All", 0);
        c = en0Var;
        en0 en0Var2 = new en0("Disabled", 1);
        d = en0Var2;
        en0 en0Var3 = new en0("Updated", 2);
        e = en0Var3;
        en0 en0Var4 = new en0("Enabled", 3);
        f = en0Var4;
        en0 en0Var5 = new en0("Suspended", 4);
        g = en0Var5;
        h = new en0[]{en0Var, en0Var2, en0Var3, en0Var4, en0Var5};
    }

    public static en0 valueOf(String str) {
        return (en0) Enum.valueOf(en0.class, str);
    }

    public static en0[] values() {
        return (en0[]) h.clone();
    }
}
