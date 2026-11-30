package a;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class a11 {

    /* renamed from: a, reason: collision with root package name */
    public static final y01 f10a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [a.zx] */
    static {
        String str;
        Object next;
        int i = zm1.f773a;
        y01 y01Var = null;
        try {
            str = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null) {
            Boolean.parseBoolean(str);
        }
        Iterator x = dl1.x();
        xk1.A(x, "<this>");
        yt1 yt1Var = new yt1(4, x);
        if (!(yt1Var instanceof zx)) {
            yt1Var = new zx(yt1Var);
        }
        List Y1 = uj1.Y1(yt1Var);
        Iterator it = Y1.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int a2 = ((z01) next).a();
                do {
                    Object next2 = it.next();
                    int a3 = ((z01) next2).a();
                    if (a2 < a3) {
                        next = next2;
                        a2 = a3;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        z01 z01Var = (z01) next;
        if (z01Var != null) {
            try {
                y01Var = z01Var.c(Y1);
            } catch (Throwable unused2) {
                z01Var.b();
            }
            if (y01Var != null) {
                f10a = y01Var;
                return;
            }
        }
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }
}
