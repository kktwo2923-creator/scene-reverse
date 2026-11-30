package a;

import android.content.Context;

/* loaded from: classes.dex */
public final class rv {

    /* renamed from: a, reason: collision with root package name */
    public final Context f524a;
    public final Runnable b;
    public final Runnable c;

    public rv(Context context, Runnable runnable, Runnable runnable2) {
        xk1.A(context, "context");
        this.f524a = context;
        this.b = runnable;
        this.c = runnable2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0113 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0112 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(kz kzVar) {
        nv nvVar;
        Object obj;
        int i;
        rv rvVar;
        String u;
        rv rvVar2;
        String str;
        if (kzVar instanceof nv) {
            nvVar = (nv) kzVar;
            int i2 = nvVar.j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nvVar.j = i2 - Integer.MIN_VALUE;
                obj = nvVar.h;
                m00 m00Var = m00.c;
                i = nvVar.j;
                ur1 ur1Var = ur1.f627a;
                mz mzVar = mz.c;
                sd0 sd0Var = sd0.c;
                if (i != 0) {
                    xk1.B1(obj);
                    f30 f30Var = f30.f142a;
                    if (xk1.g(f30.u(), "root")) {
                        Runnable runnable = this.b;
                        if (runnable != null) {
                            runnable.run();
                        }
                        return ur1Var;
                    }
                    nvVar.f = this;
                    nvVar.j = 1;
                    obj = f30Var.H("root", nvVar);
                    if (obj == m00Var) {
                        return m00Var;
                    }
                    rvVar = this;
                } else if (i == 1) {
                    rvVar = nvVar.f;
                    xk1.B1(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                xk1.B1(obj);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str = nvVar.g;
                        rvVar2 = nvVar.f;
                        xk1.B1(obj);
                        j40 j40Var = za0.f763a;
                        y01 y01Var = a11.f10a;
                        ov ovVar = new ov(rvVar2, str, (String) obj, null);
                        nvVar.f = null;
                        nvVar.g = null;
                        nvVar.j = 4;
                        return q30.L1(y01Var, ovVar, nvVar) != m00Var ? m00Var : ur1Var;
                    }
                    rvVar = nvVar.f;
                    xk1.B1(obj);
                    f30 f30Var2 = f30.f142a;
                    u = f30.u();
                    if (!xk1.g(u, "root")) {
                        if (rvVar.b != null) {
                            j40 j40Var2 = za0.f763a;
                            y01 y01Var2 = a11.f10a;
                            pv pvVar = new pv(rvVar, null);
                            c00 O = q30.O(sd0Var, y01Var2, true);
                            j40 j40Var3 = za0.f763a;
                            if (O != j40Var3 && O.g(mzVar) == null) {
                                O = O.c(j40Var3);
                            }
                            f sl1Var = new sl1(O, true);
                            sl1Var.S(1, sl1Var, pvVar);
                        }
                        return ur1Var;
                    }
                    nvVar.f = rvVar;
                    nvVar.g = u;
                    nvVar.j = 3;
                    obj = f30Var2.S(nvVar);
                    if (obj == m00Var) {
                        return m00Var;
                    }
                    rvVar2 = rvVar;
                    str = u;
                    j40 j40Var4 = za0.f763a;
                    y01 y01Var3 = a11.f10a;
                    ov ovVar2 = new ov(rvVar2, str, (String) obj, null);
                    nvVar.f = null;
                    nvVar.g = null;
                    nvVar.j = 4;
                    if (q30.L1(y01Var3, ovVar2, nvVar) != m00Var) {
                    }
                }
                if (!((Boolean) obj).booleanValue()) {
                    if (rvVar.b != null) {
                        j40 j40Var5 = za0.f763a;
                        y01 y01Var4 = a11.f10a;
                        pv pvVar2 = new pv(rvVar, null);
                        c00 O2 = q30.O(sd0Var, y01Var4, true);
                        j40 j40Var6 = za0.f763a;
                        if (O2 != j40Var6 && O2.g(mzVar) == null) {
                            O2 = O2.c(j40Var6);
                        }
                        f sl1Var2 = new sl1(O2, true);
                        sl1Var2.S(1, sl1Var2, pvVar2);
                    }
                    return ur1Var;
                }
                nvVar.f = rvVar;
                nvVar.j = 2;
                if (q30.I(300L, nvVar) == m00Var) {
                    return m00Var;
                }
                f30 f30Var22 = f30.f142a;
                u = f30.u();
                if (!xk1.g(u, "root")) {
                }
            }
        }
        nvVar = new nv(this, kzVar);
        obj = nvVar.h;
        m00 m00Var2 = m00.c;
        i = nvVar.j;
        ur1 ur1Var2 = ur1.f627a;
        mz mzVar2 = mz.c;
        sd0 sd0Var2 = sd0.c;
        if (i != 0) {
        }
        if (!((Boolean) obj).booleanValue()) {
        }
    }
}
