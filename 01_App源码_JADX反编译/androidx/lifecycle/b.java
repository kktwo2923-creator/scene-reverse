package androidx.lifecycle;

import a.a01;
import a.dl1;
import a.hq;
import a.k80;
import a.ly0;
import a.of1;
import a.pf1;
import a.sf1;
import a.y1;
import a.zz0;
import android.util.Log;
import android.view.View;
import java.util.Map;

/* loaded from: classes.dex */
public class b {
    public static final Object j = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Object f790a;
    public final sf1 b = new sf1();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;

    public b() {
        Object obj = j;
        this.f = obj;
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        if (!hq.X1().E.X1()) {
            throw new IllegalStateException(dl1.i("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(a01 a01Var) {
        if (a01Var.d) {
            if (!a01Var.e()) {
                a01Var.b(false);
                return;
            }
            int i = a01Var.e;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            a01Var.e = i2;
            y1 y1Var = a01Var.c;
            Object obj = this.e;
            y1Var.getClass();
            if (((ly0) obj) != null) {
                k80 k80Var = (k80) y1Var.d;
                if (k80Var.d0) {
                    View N = k80Var.N();
                    if (N.getParent() != null) {
                        throw new IllegalStateException("DialogFragment can not be attached to a container view");
                    }
                    if (k80Var.h0 != null) {
                        if (Log.isLoggable("FragmentManager", 3)) {
                            Log.d("FragmentManager", "DialogFragment " + y1Var + " setting the content view on " + k80Var.h0);
                        }
                        k80Var.h0.setContentView(N);
                    }
                }
            }
        }
    }

    public final void c(a01 a01Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (a01Var != null) {
                b(a01Var);
                a01Var = null;
            } else {
                sf1 sf1Var = this.b;
                sf1Var.getClass();
                pf1 pf1Var = new pf1(sf1Var);
                sf1Var.e.put(pf1Var, Boolean.FALSE);
                while (pf1Var.hasNext()) {
                    b((a01) ((Map.Entry) pf1Var.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(y1 y1Var) {
        Object obj;
        a("observeForever");
        zz0 zz0Var = new zz0(this, y1Var);
        sf1 sf1Var = this.b;
        of1 a2 = sf1Var.a(y1Var);
        if (a2 != null) {
            obj = a2.d;
        } else {
            of1 of1Var = new of1(y1Var, zz0Var);
            sf1Var.f++;
            of1 of1Var2 = sf1Var.d;
            if (of1Var2 == null) {
                sf1Var.c = of1Var;
                sf1Var.d = of1Var;
            } else {
                of1Var2.e = of1Var;
                of1Var.f = of1Var2;
                sf1Var.d = of1Var;
            }
            obj = null;
        }
        a01 a01Var = (a01) obj;
        if (a01Var instanceof LiveData$LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (a01Var != null) {
            return;
        }
        zz0Var.b(true);
    }

    public final void e(Object obj) {
        a("setValue");
        this.g++;
        this.e = obj;
        c(null);
    }
}
