package a;

/* loaded from: classes.dex */
public abstract class x30 {

    /* renamed from: a, reason: collision with root package name */
    public static final u40 f699a;

    static {
        String str;
        u40 u40Var;
        int i = zm1.f773a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null || !Boolean.parseBoolean(str)) {
            u40Var = w30.l;
        } else {
            j40 j40Var = za0.f763a;
            nz nzVar = a11.f10a;
            zt0 zt0Var = ((zt0) nzVar).h;
            u40Var = !(nzVar instanceof u40) ? w30.l : (u40) nzVar;
        }
        f699a = u40Var;
    }
}
