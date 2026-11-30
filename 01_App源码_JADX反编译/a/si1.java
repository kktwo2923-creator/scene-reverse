package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class si1 {
    public static final si1 c;
    public static final si1 d;
    public static final si1 e;
    public static final si1 f;
    public static final si1 g;
    public static final si1 h;
    public static final si1 i;
    public static final si1 j;
    public static final si1 k;
    public static final si1 l;
    public static final si1 m;
    public static final si1 n;
    public static final /* synthetic */ si1[] o;

    static {
        si1 si1Var = new si1("SOLID_RED", 0);
        c = si1Var;
        si1 si1Var2 = new si1("SOLID_GREEN", 1);
        d = si1Var2;
        si1 si1Var3 = new si1("SOLID_BLUE", 2);
        e = si1Var3;
        si1 si1Var4 = new si1("SOLID_WHITE", 3);
        f = si1Var4;
        si1 si1Var5 = new si1("SOLID_BLACK", 4);
        g = si1Var5;
        si1 si1Var6 = new si1("SOLID_GREY", 5);
        h = si1Var6;
        si1 si1Var7 = new si1("SOLID_GREY_DARK", 6);
        i = si1Var7;
        si1 si1Var8 = new si1("LINEAR_GRADIENT_GREY_H", 7);
        j = si1Var8;
        si1 si1Var9 = new si1("LINEAR_GRADIENT_GREY_H_R", 8);
        k = si1Var9;
        si1 si1Var10 = new si1("LINEAR_GRADIENT_GREY_V", 9);
        l = si1Var10;
        si1 si1Var11 = new si1("LINEAR_GRADIENT_GREY_V_R", 10);
        m = si1Var11;
        si1 si1Var12 = new si1("STANDBY", 11);
        n = si1Var12;
        o = new si1[]{si1Var, si1Var2, si1Var3, si1Var4, si1Var5, si1Var6, si1Var7, si1Var8, si1Var9, si1Var10, si1Var11, si1Var12};
    }

    public static si1 valueOf(String str) {
        return (si1) Enum.valueOf(si1.class, str);
    }

    public static si1[] values() {
        return (si1[]) o.clone();
    }
}
