package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class dy0 {
    private static final /* synthetic */ dy0[] $VALUES;
    public static final by0 Companion;
    public static final dy0 ON_ANY;
    public static final dy0 ON_CREATE;
    public static final dy0 ON_DESTROY;
    public static final dy0 ON_PAUSE;
    public static final dy0 ON_RESUME;
    public static final dy0 ON_START;
    public static final dy0 ON_STOP;

    static {
        dy0 dy0Var = new dy0("ON_CREATE", 0);
        ON_CREATE = dy0Var;
        dy0 dy0Var2 = new dy0("ON_START", 1);
        ON_START = dy0Var2;
        dy0 dy0Var3 = new dy0("ON_RESUME", 2);
        ON_RESUME = dy0Var3;
        dy0 dy0Var4 = new dy0("ON_PAUSE", 3);
        ON_PAUSE = dy0Var4;
        dy0 dy0Var5 = new dy0("ON_STOP", 4);
        ON_STOP = dy0Var5;
        dy0 dy0Var6 = new dy0("ON_DESTROY", 5);
        ON_DESTROY = dy0Var6;
        dy0 dy0Var7 = new dy0("ON_ANY", 6);
        ON_ANY = dy0Var7;
        $VALUES = new dy0[]{dy0Var, dy0Var2, dy0Var3, dy0Var4, dy0Var5, dy0Var6, dy0Var7};
        Companion = new by0();
    }

    public static dy0 valueOf(String str) {
        return (dy0) Enum.valueOf(dy0.class, str);
    }

    public static dy0[] values() {
        return (dy0[]) $VALUES.clone();
    }

    public final ey0 a() {
        switch (cy0.f93a[ordinal()]) {
            case 1:
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                return ey0.e;
            case 3:
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                return ey0.f;
            case 5:
                return ey0.g;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                return ey0.c;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
