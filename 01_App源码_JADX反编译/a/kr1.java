package a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public abstract class kr1 {

    /* renamed from: a, reason: collision with root package name */
    public static final ux0 f326a;
    public static final t01 b;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            f326a = new or1();
        } else if (i >= 28) {
            f326a = new nr1();
        } else {
            f326a = new mr1();
        }
        b = new t01(16);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002b, code lost:
    
        if (r3.equals(r5) == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, ll0 ll0Var, Resources resources, int i, String str, int i2, int i3, xk1 xk1Var, boolean z) {
        Typeface v;
        Typeface typeface;
        Typeface typeface2;
        int i4 = -3;
        if (ll0Var instanceof ol0) {
            ol0 ol0Var = (ol0) ll0Var;
            String str2 = ol0Var.d;
            v = null;
            int i5 = 0;
            if (str2 != null && !str2.isEmpty()) {
                typeface = Typeface.create(str2, 0);
                Typeface create = Typeface.create(Typeface.DEFAULT, 0);
                if (typeface != null) {
                }
            }
            typeface = null;
            if (typeface != null) {
                if (xk1Var != null) {
                    xk1Var.s(typeface);
                }
                return typeface;
            }
            int i6 = 1;
            boolean z2 = !z ? xk1Var != null : ol0Var.c != 0;
            int i7 = z ? ol0Var.b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            ux0 ux0Var = new ux0(xk1Var);
            rm rmVar = ol0Var.f439a;
            sn snVar = new sn(ux0Var, 4, handler);
            if (z2) {
                t01 t01Var = jl0.f282a;
                String str3 = ((String) rmVar.g) + "-" + i3;
                typeface2 = (Typeface) jl0.f282a.a(str3);
                if (typeface2 != null) {
                    ((Handler) snVar.e).post(new zt(snVar, (ux0) snVar.d, typeface2, i5));
                } else if (i7 == -1) {
                    il0 a2 = jl0.a(str3, context, rmVar, i3);
                    snVar.B(a2);
                    v = a2.f247a;
                } else {
                    try {
                        try {
                            try {
                                il0 il0Var = (il0) jl0.b.submit(new gl0(str3, context, rmVar, i3, 0)).get(i7, TimeUnit.MILLISECONDS);
                                snVar.B(il0Var);
                                v = il0Var.f247a;
                            } catch (InterruptedException e) {
                                throw e;
                            }
                        } catch (ExecutionException e2) {
                            throw new RuntimeException(e2);
                        } catch (TimeoutException unused) {
                            throw new InterruptedException("timeout");
                        }
                    } catch (InterruptedException unused2) {
                        ((Handler) snVar.e).post(new ox(snVar, (ux0) snVar.d, i4, 3));
                    }
                }
            } else {
                t01 t01Var2 = jl0.f282a;
                String str4 = ((String) rmVar.g) + "-" + i3;
                typeface2 = (Typeface) jl0.f282a.a(str4);
                if (typeface2 != null) {
                    ((Handler) snVar.e).post(new zt(snVar, (ux0) snVar.d, typeface2, i5));
                } else {
                    hl0 hl0Var = new hl0(i5, snVar);
                    synchronized (jl0.c) {
                        try {
                            sk1 sk1Var = jl0.d;
                            ArrayList arrayList = (ArrayList) sk1Var.getOrDefault(str4, null);
                            if (arrayList != null) {
                                arrayList.add(hl0Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(hl0Var);
                                sk1Var.put(str4, arrayList2);
                                jl0.b.execute(new zt(Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler(), new gl0(str4, context, rmVar, i3, 1), new hl0(i6, str4), 2));
                            }
                        } finally {
                        }
                    }
                }
            }
            v = typeface2;
        } else {
            v = f326a.v(context, (ml0) ll0Var, resources, i3);
            if (xk1Var != null) {
                if (v != null) {
                    xk1Var.s(v);
                } else {
                    xk1Var.r(-3);
                }
            }
        }
        if (v != null) {
            b.b(b(resources, i, str, i2, i3), v);
        }
        return v;
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
