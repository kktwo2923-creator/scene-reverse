package a;

import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class kl1 {

    /* renamed from: a, reason: collision with root package name */
    public int f319a;
    public int b;
    public final tm0 c;
    public final ArrayList d;
    public final HashSet e;
    public boolean f;
    public boolean g;
    public final androidx.fragment.app.a h;

    public kl1(int i, int i2, androidx.fragment.app.a aVar, iu iuVar) {
        tm0 tm0Var = aVar.c;
        this.d = new ArrayList();
        this.e = new HashSet();
        this.f = false;
        this.g = false;
        this.f319a = i;
        this.b = i2;
        this.c = tm0Var;
        iuVar.b(new y1(2, this));
        this.h = aVar;
    }

    public final void a() {
        if (this.f) {
            return;
        }
        this.f = true;
        HashSet hashSet = this.e;
        if (hashSet.isEmpty()) {
            b();
            return;
        }
        Iterator it = new ArrayList(hashSet).iterator();
        while (it.hasNext()) {
            ((iu) it.next()).a();
        }
    }

    public final void b() {
        if (!this.g) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.g = true;
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.h.k();
    }

    public final void c(int i, int i2) {
        if (i2 == 0) {
            throw null;
        }
        int i3 = i2 - 1;
        tm0 tm0Var = this.c;
        if (i3 == 0) {
            if (this.f319a != 1) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + tm0Var + " mFinalState = " + wk1.j(this.f319a) + " -> " + wk1.j(i) + ". ");
                }
                this.f319a = i;
                return;
            }
            return;
        }
        if (i3 == 1) {
            if (this.f319a == 1) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + tm0Var + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + wk1.i(this.b) + " to ADDING.");
                }
                this.f319a = 2;
                this.b = 2;
                return;
            }
            return;
        }
        if (i3 != 2) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "SpecialEffectsController: For fragment " + tm0Var + " mFinalState = " + wk1.j(this.f319a) + " -> REMOVED. mLifecycleImpact  = " + wk1.i(this.b) + " to REMOVING.");
        }
        this.f319a = 1;
        this.b = 3;
    }

    public final void d() {
        if (this.b == 2) {
            androidx.fragment.app.a aVar = this.h;
            tm0 tm0Var = aVar.c;
            View findFocus = tm0Var.H.findFocus();
            if (findFocus != null) {
                tm0Var.c().o = findFocus;
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + tm0Var);
                }
            }
            View N = this.c.N();
            if (N.getParent() == null) {
                aVar.b();
                N.setAlpha(0.0f);
            }
            if (N.getAlpha() == 0.0f && N.getVisibility() == 0) {
                N.setVisibility(4);
            }
            rm0 rm0Var = tm0Var.K;
            N.setAlpha(rm0Var == null ? 1.0f : rm0Var.n);
        }
    }

    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final String toString() {
        return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + wk1.j(this.f319a) + "} {mLifecycleImpact = " + wk1.i(this.b) + "} {mFragment = " + this.c + "}";
    }
}
