package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class y00 {
    public static final y00 c;
    public static final y00 d;
    public static final /* synthetic */ y00[] e;

    static {
        y00 y00Var = new y00("INSTRUCTIONS", 0);
        c = y00Var;
        y00 y00Var2 = new y00("IPC", 1);
        d = y00Var2;
        e = new y00[]{y00Var, y00Var2};
    }

    public static y00 valueOf(String str) {
        return (y00) Enum.valueOf(y00.class, str);
    }

    public static y00[] values() {
        return (y00[]) e.clone();
    }
}
