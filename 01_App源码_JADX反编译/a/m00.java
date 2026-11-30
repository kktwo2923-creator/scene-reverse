package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class m00 {
    public static final m00 c;
    public static final /* synthetic */ m00[] d;

    static {
        m00 m00Var = new m00("COROUTINE_SUSPENDED", 0);
        c = m00Var;
        d = new m00[]{m00Var, new m00("UNDECIDED", 1), new m00("RESUMED", 2)};
    }

    public static m00 valueOf(String str) {
        return (m00) Enum.valueOf(m00.class, str);
    }

    public static m00[] values() {
        return (m00[]) d.clone();
    }
}
