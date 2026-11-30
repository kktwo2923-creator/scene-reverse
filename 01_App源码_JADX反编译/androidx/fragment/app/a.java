package androidx.fragment.app;

import a.bt1;
import a.ct1;
import a.dg1;
import a.dl1;
import a.dy0;
import a.eo0;
import a.ey0;
import a.fm1;
import a.io0;
import a.jy0;
import a.kl1;
import a.ll1;
import a.ly0;
import a.mu1;
import a.nu1;
import a.oo0;
import a.po0;
import a.qp0;
import a.qt1;
import a.rm0;
import a.ro0;
import a.rp0;
import a.sn;
import a.tm0;
import a.uo0;
import a.wk1;
import a.wm0;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final sn f789a;
    public final rp0 b;
    public final tm0 c;
    public boolean d = false;
    public int e = -1;

    public a(sn snVar, rp0 rp0Var, tm0 tm0Var) {
        this.f789a = snVar;
        this.b = rp0Var;
        this.c = tm0Var;
    }

    public a(sn snVar, rp0 rp0Var, tm0 tm0Var, qp0 qp0Var) {
        this.f789a = snVar;
        this.b = rp0Var;
        this.c = tm0Var;
        tm0Var.e = null;
        tm0Var.f = null;
        tm0Var.t = 0;
        tm0Var.q = false;
        tm0Var.n = false;
        tm0 tm0Var2 = tm0Var.j;
        tm0Var.k = tm0Var2 != null ? tm0Var2.h : null;
        tm0Var.j = null;
        Bundle bundle = qp0Var.o;
        if (bundle != null) {
            tm0Var.d = bundle;
        } else {
            tm0Var.d = new Bundle();
        }
    }

    public a(sn snVar, rp0 rp0Var, ClassLoader classLoader, io0 io0Var, qp0 qp0Var) {
        this.f789a = snVar;
        this.b = rp0Var;
        tm0 a2 = io0Var.a(qp0Var.c);
        this.c = a2;
        Bundle bundle = qp0Var.l;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        a2.Q(bundle);
        a2.h = qp0Var.d;
        a2.p = qp0Var.e;
        a2.r = true;
        a2.y = qp0Var.f;
        a2.z = qp0Var.g;
        a2.A = qp0Var.h;
        a2.D = qp0Var.i;
        a2.o = qp0Var.j;
        a2.C = qp0Var.k;
        a2.B = qp0Var.m;
        a2.P = ey0.values()[qp0Var.n];
        Bundle bundle2 = qp0Var.o;
        if (bundle2 != null) {
            a2.d = bundle2;
        } else {
            a2.d = new Bundle();
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a2);
        }
    }

    public final void a() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        tm0 tm0Var = this.c;
        if (isLoggable) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + tm0Var);
        }
        Bundle bundle = tm0Var.d;
        tm0Var.w.H();
        tm0Var.c = 3;
        tm0Var.F = false;
        tm0Var.p();
        if (!tm0Var.F) {
            throw new fm1(dl1.g("Fragment ", tm0Var, " did not call through to super.onActivityCreated()"));
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + tm0Var);
        }
        View view = tm0Var.H;
        if (view != null) {
            Bundle bundle2 = tm0Var.d;
            SparseArray<Parcelable> sparseArray = tm0Var.e;
            if (sparseArray != null) {
                view.restoreHierarchyState(sparseArray);
                tm0Var.e = null;
            }
            if (tm0Var.H != null) {
                tm0Var.R.e.b(tm0Var.f);
                tm0Var.f = null;
            }
            tm0Var.F = false;
            tm0Var.E(bundle2);
            if (!tm0Var.F) {
                throw new fm1(dl1.g("Fragment ", tm0Var, " did not call through to super.onViewStateRestored()"));
            }
            if (tm0Var.H != null) {
                tm0Var.R.a(dy0.ON_CREATE);
            }
        }
        tm0Var.d = null;
        po0 po0Var = tm0Var.w;
        po0Var.B = false;
        po0Var.C = false;
        po0Var.I.i = false;
        po0Var.p(4);
        this.f789a.a(false);
    }

    public final void b() {
        View view;
        View view2;
        rp0 rp0Var = this.b;
        rp0Var.getClass();
        tm0 tm0Var = this.c;
        ViewGroup viewGroup = tm0Var.G;
        int i = -1;
        if (viewGroup != null) {
            ArrayList arrayList = rp0Var.f515a;
            int indexOf = arrayList.indexOf(tm0Var);
            int i2 = indexOf - 1;
            while (true) {
                if (i2 < 0) {
                    while (true) {
                        indexOf++;
                        if (indexOf >= arrayList.size()) {
                            break;
                        }
                        tm0 tm0Var2 = (tm0) arrayList.get(indexOf);
                        if (tm0Var2.G == viewGroup && (view = tm0Var2.H) != null) {
                            i = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    tm0 tm0Var3 = (tm0) arrayList.get(i2);
                    if (tm0Var3.G == viewGroup && (view2 = tm0Var3.H) != null) {
                        i = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i2--;
                }
            }
        }
        tm0Var.G.addView(tm0Var.H, i);
    }

    public final void c() {
        a aVar;
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        tm0 tm0Var = this.c;
        if (isLoggable) {
            Log.d("FragmentManager", "moveto ATTACHED: " + tm0Var);
        }
        tm0 tm0Var2 = tm0Var.j;
        rp0 rp0Var = this.b;
        if (tm0Var2 != null) {
            aVar = (a) rp0Var.b.get(tm0Var2.h);
            if (aVar == null) {
                throw new IllegalStateException("Fragment " + tm0Var + " declared target fragment " + tm0Var.j + " that does not belong to this FragmentManager!");
            }
            tm0Var.k = tm0Var.j.h;
            tm0Var.j = null;
        } else {
            String str = tm0Var.k;
            if (str != null) {
                aVar = (a) rp0Var.b.get(str);
                if (aVar == null) {
                    StringBuilder sb = new StringBuilder("Fragment ");
                    sb.append(tm0Var);
                    sb.append(" declared target fragment ");
                    throw new IllegalStateException(dl1.k(sb, tm0Var.k, " that does not belong to this FragmentManager!"));
                }
            } else {
                aVar = null;
            }
        }
        if (aVar != null) {
            aVar.k();
        }
        oo0 oo0Var = tm0Var.u;
        tm0Var.v = oo0Var.q;
        tm0Var.x = oo0Var.s;
        sn snVar = this.f789a;
        snVar.h(false);
        ArrayList arrayList = tm0Var.U;
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            dl1.t(it.next());
            throw null;
        }
        arrayList.clear();
        tm0Var.w.b(tm0Var.v, tm0Var.a(), tm0Var);
        tm0Var.c = 0;
        tm0Var.F = false;
        tm0Var.r(tm0Var.v.W);
        if (!tm0Var.F) {
            throw new fm1(dl1.g("Fragment ", tm0Var, " did not call through to super.onAttach()"));
        }
        Iterator it2 = tm0Var.u.o.iterator();
        while (it2.hasNext()) {
            ((uo0) it2.next()).a(tm0Var);
        }
        po0 po0Var = tm0Var.w;
        po0Var.B = false;
        po0Var.C = false;
        po0Var.I.i = false;
        po0Var.p(0);
        snVar.b(false);
    }

    public final int d() {
        kl1 kl1Var;
        tm0 tm0Var = this.c;
        if (tm0Var.u == null) {
            return tm0Var.c;
        }
        int i = this.e;
        int ordinal = tm0Var.P.ordinal();
        if (ordinal == 1) {
            i = Math.min(i, 0);
        } else if (ordinal == 2) {
            i = Math.min(i, 1);
        } else if (ordinal == 3) {
            i = Math.min(i, 5);
        } else if (ordinal != 4) {
            i = Math.min(i, -1);
        }
        if (tm0Var.p) {
            if (tm0Var.q) {
                i = Math.max(this.e, 2);
                View view = tm0Var.H;
                if (view != null && view.getParent() == null) {
                    i = Math.min(i, 2);
                }
            } else {
                i = this.e < 4 ? Math.min(i, tm0Var.c) : Math.min(i, 1);
            }
        }
        if (!tm0Var.n) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = tm0Var.G;
        if (viewGroup != null) {
            ll1 f = ll1.f(viewGroup, tm0Var.h().A());
            f.getClass();
            kl1 d = f.d(tm0Var);
            r6 = d != null ? d.b : 0;
            Iterator it = f.c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    kl1Var = null;
                    break;
                }
                kl1Var = (kl1) it.next();
                if (kl1Var.c.equals(tm0Var) && !kl1Var.f) {
                    break;
                }
            }
            if (kl1Var != null && (r6 == 0 || r6 == 1)) {
                r6 = kl1Var.b;
            }
        }
        if (r6 == 2) {
            i = Math.min(i, 6);
        } else if (r6 == 3) {
            i = Math.max(i, 3);
        } else if (tm0Var.o) {
            i = tm0Var.t > 0 ? Math.min(i, 1) : Math.min(i, -1);
        }
        if (tm0Var.I && tm0Var.c < 5) {
            i = Math.min(i, 4);
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + tm0Var);
        }
        return i;
    }

    public final void e() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        final tm0 tm0Var = this.c;
        if (isLoggable) {
            Log.d("FragmentManager", "moveto CREATED: " + tm0Var);
        }
        if (tm0Var.O) {
            tm0Var.O(tm0Var.d);
            tm0Var.c = 1;
            return;
        }
        sn snVar = this.f789a;
        snVar.i(false);
        Bundle bundle = tm0Var.d;
        tm0Var.w.H();
        tm0Var.c = 1;
        tm0Var.F = false;
        tm0Var.Q.a(new jy0() { // from class: androidx.fragment.app.Fragment$5
            @Override // a.jy0
            public final void c(ly0 ly0Var, dy0 dy0Var) {
                View view;
                if (dy0Var != dy0.ON_STOP || (view = tm0.this.H) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
            }
        });
        tm0Var.T.b(bundle);
        tm0Var.s(bundle);
        tm0Var.O = true;
        if (!tm0Var.F) {
            throw new fm1(dl1.g("Fragment ", tm0Var, " did not call through to super.onCreate()"));
        }
        tm0Var.Q.e(dy0.ON_CREATE);
        snVar.c(false);
    }

    public final void f() {
        String str;
        tm0 tm0Var = this.c;
        if (tm0Var.p) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + tm0Var);
        }
        LayoutInflater x = tm0Var.x(tm0Var.d);
        tm0Var.N = x;
        ViewGroup viewGroup = tm0Var.G;
        if (viewGroup == null) {
            int i = tm0Var.z;
            if (i == 0) {
                viewGroup = null;
            } else {
                if (i == -1) {
                    throw new IllegalArgumentException(dl1.g("Cannot create fragment ", tm0Var, " for a container view with no id"));
                }
                viewGroup = (ViewGroup) tm0Var.u.r.V0(i);
                if (viewGroup == null && !tm0Var.r) {
                    try {
                        str = tm0Var.j().getResourceName(tm0Var.z);
                    } catch (Resources.NotFoundException unused) {
                        str = "unknown";
                    }
                    throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(tm0Var.z) + " (" + str + ") for fragment " + tm0Var);
                }
            }
        }
        tm0Var.G = viewGroup;
        tm0Var.F(x, viewGroup, tm0Var.d);
        View view = tm0Var.H;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            tm0Var.H.setTag(R.id.fragment_container_view_tag, tm0Var);
            if (viewGroup != null) {
                b();
            }
            if (tm0Var.B) {
                tm0Var.H.setVisibility(8);
            }
            View view2 = tm0Var.H;
            WeakHashMap weakHashMap = qt1.f501a;
            if (bt1.b(view2)) {
                ct1.c(tm0Var.H);
            } else {
                View view3 = tm0Var.H;
                view3.addOnAttachStateChangeListener(new eo0(this, view3));
            }
            tm0Var.D(tm0Var.H, tm0Var.d);
            tm0Var.w.p(2);
            this.f789a.n(false);
            int visibility = tm0Var.H.getVisibility();
            tm0Var.c().n = tm0Var.H.getAlpha();
            if (tm0Var.G != null && visibility == 0) {
                View findFocus = tm0Var.H.findFocus();
                if (findFocus != null) {
                    tm0Var.c().o = findFocus;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + tm0Var);
                    }
                }
                tm0Var.H.setAlpha(0.0f);
            }
        }
        tm0Var.c = 2;
    }

    public final void g() {
        tm0 b;
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        tm0 tm0Var = this.c;
        if (isLoggable) {
            Log.d("FragmentManager", "movefrom CREATED: " + tm0Var);
        }
        boolean z = true;
        boolean z2 = tm0Var.o && tm0Var.t <= 0;
        rp0 rp0Var = this.b;
        if (!z2) {
            ro0 ro0Var = rp0Var.c;
            if (ro0Var.d.containsKey(tm0Var.h) && ro0Var.g && !ro0Var.h) {
                String str = tm0Var.k;
                if (str != null && (b = rp0Var.b(str)) != null && b.D) {
                    tm0Var.j = b;
                }
                tm0Var.c = 0;
                return;
            }
        }
        wm0 wm0Var = tm0Var.v;
        if (wm0Var instanceof nu1) {
            z = rp0Var.c.h;
        } else {
            Context context = wm0Var.W;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z2 || z) {
            ro0 ro0Var2 = rp0Var.c;
            ro0Var2.getClass();
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "Clearing non-config state for " + tm0Var);
            }
            HashMap hashMap = ro0Var2.e;
            ro0 ro0Var3 = (ro0) hashMap.get(tm0Var.h);
            if (ro0Var3 != null) {
                ro0Var3.b();
                hashMap.remove(tm0Var.h);
            }
            HashMap hashMap2 = ro0Var2.f;
            mu1 mu1Var = (mu1) hashMap2.get(tm0Var.h);
            if (mu1Var != null) {
                mu1Var.a();
                hashMap2.remove(tm0Var.h);
            }
        }
        tm0Var.w.k();
        tm0Var.Q.e(dy0.ON_DESTROY);
        tm0Var.c = 0;
        tm0Var.F = false;
        tm0Var.O = false;
        tm0Var.u();
        if (!tm0Var.F) {
            throw new fm1(dl1.g("Fragment ", tm0Var, " did not call through to super.onDestroy()"));
        }
        this.f789a.e(false);
        Iterator it = rp0Var.d().iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                String str2 = tm0Var.h;
                tm0 tm0Var2 = aVar.c;
                if (str2.equals(tm0Var2.k)) {
                    tm0Var2.j = tm0Var;
                    tm0Var2.k = null;
                }
            }
        }
        String str3 = tm0Var.k;
        if (str3 != null) {
            tm0Var.j = rp0Var.b(str3);
        }
        rp0Var.h(this);
    }

    public final void h() {
        View view;
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        tm0 tm0Var = this.c;
        if (isLoggable) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + tm0Var);
        }
        ViewGroup viewGroup = tm0Var.G;
        if (viewGroup != null && (view = tm0Var.H) != null) {
            viewGroup.removeView(view);
        }
        tm0Var.G();
        this.f789a.o(false);
        tm0Var.G = null;
        tm0Var.H = null;
        tm0Var.R = null;
        tm0Var.S.e(null);
        tm0Var.q = false;
    }

    public final void i() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        tm0 tm0Var = this.c;
        if (isLoggable) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + tm0Var);
        }
        tm0Var.c = -1;
        tm0Var.F = false;
        tm0Var.w();
        tm0Var.N = null;
        if (!tm0Var.F) {
            throw new fm1(dl1.g("Fragment ", tm0Var, " did not call through to super.onDetach()"));
        }
        po0 po0Var = tm0Var.w;
        if (!po0Var.D) {
            po0Var.k();
            tm0Var.w = new po0();
        }
        this.f789a.f(false);
        tm0Var.c = -1;
        tm0Var.v = null;
        tm0Var.x = null;
        tm0Var.u = null;
        if (!tm0Var.o || tm0Var.t > 0) {
            ro0 ro0Var = this.b.c;
            if (ro0Var.d.containsKey(tm0Var.h) && ro0Var.g && !ro0Var.h) {
                return;
            }
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "initState called for fragment: " + tm0Var);
        }
        tm0Var.Q = new androidx.lifecycle.a(tm0Var);
        tm0Var.T = new dg1(tm0Var);
        tm0Var.h = UUID.randomUUID().toString();
        tm0Var.n = false;
        tm0Var.o = false;
        tm0Var.p = false;
        tm0Var.q = false;
        tm0Var.r = false;
        tm0Var.t = 0;
        tm0Var.u = null;
        tm0Var.w = new po0();
        tm0Var.v = null;
        tm0Var.y = 0;
        tm0Var.z = 0;
        tm0Var.A = null;
        tm0Var.B = false;
        tm0Var.C = false;
    }

    public final void j() {
        tm0 tm0Var = this.c;
        if (tm0Var.p && tm0Var.q && !tm0Var.s) {
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + tm0Var);
            }
            LayoutInflater x = tm0Var.x(tm0Var.d);
            tm0Var.N = x;
            tm0Var.F(x, null, tm0Var.d);
            View view = tm0Var.H;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                tm0Var.H.setTag(R.id.fragment_container_view_tag, tm0Var);
                if (tm0Var.B) {
                    tm0Var.H.setVisibility(8);
                }
                tm0Var.D(tm0Var.H, tm0Var.d);
                tm0Var.w.p(2);
                this.f789a.n(false);
                tm0Var.c = 2;
            }
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean z = this.d;
        tm0 tm0Var = this.c;
        if (z) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + tm0Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            while (true) {
                int d = d();
                int i = tm0Var.c;
                if (d == i) {
                    if (tm0Var.L) {
                        if (tm0Var.H != null && (viewGroup = tm0Var.G) != null) {
                            ll1 f = ll1.f(viewGroup, tm0Var.h().A());
                            if (tm0Var.B) {
                                f.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + tm0Var);
                                }
                                f.a(3, 1, this);
                            } else {
                                f.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + tm0Var);
                                }
                                f.a(2, 1, this);
                            }
                        }
                        oo0 oo0Var = tm0Var.u;
                        if (oo0Var != null && tm0Var.n && oo0.C(tm0Var)) {
                            oo0Var.A = true;
                        }
                        tm0Var.L = false;
                    }
                    this.d = false;
                    return;
                }
                if (d <= i) {
                    switch (i - 1) {
                        case -1:
                            i();
                            break;
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            g();
                            break;
                        case 1:
                            h();
                            tm0Var.c = 1;
                            break;
                        case ShellHandlerBase.EVENT_REDE /* 2 */:
                            tm0Var.q = false;
                            tm0Var.c = 2;
                            break;
                        case 3:
                            if (Log.isLoggable("FragmentManager", 3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + tm0Var);
                            }
                            if (tm0Var.H != null && tm0Var.e == null) {
                                o();
                            }
                            if (tm0Var.H != null && (viewGroup3 = tm0Var.G) != null) {
                                ll1 f2 = ll1.f(viewGroup3, tm0Var.h().A());
                                f2.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + tm0Var);
                                }
                                f2.a(1, 3, this);
                            }
                            tm0Var.c = 3;
                            break;
                        case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                            q();
                            break;
                        case 5:
                            tm0Var.c = 5;
                            break;
                        case ShellHandlerBase.EVENT_WRITE /* 6 */:
                            l();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case ShellHandlerBase.EVENT_REDE /* 2 */:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                            if (tm0Var.H != null && (viewGroup2 = tm0Var.G) != null) {
                                ll1 f3 = ll1.f(viewGroup2, tm0Var.h().A());
                                int b = wk1.b(tm0Var.H.getVisibility());
                                f3.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + tm0Var);
                                }
                                f3.a(b, 2, this);
                            }
                            tm0Var.c = 4;
                            break;
                        case 5:
                            p();
                            break;
                        case ShellHandlerBase.EVENT_WRITE /* 6 */:
                            tm0Var.c = 6;
                            break;
                        case 7:
                            n();
                            break;
                    }
                }
            }
        } catch (Throwable th) {
            this.d = false;
            throw th;
        }
    }

    public final void l() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        tm0 tm0Var = this.c;
        if (isLoggable) {
            Log.d("FragmentManager", "movefrom RESUMED: " + tm0Var);
        }
        tm0Var.w.p(5);
        if (tm0Var.H != null) {
            tm0Var.R.a(dy0.ON_PAUSE);
        }
        tm0Var.Q.e(dy0.ON_PAUSE);
        tm0Var.c = 6;
        tm0Var.F = false;
        tm0Var.y();
        if (!tm0Var.F) {
            throw new fm1(dl1.g("Fragment ", tm0Var, " did not call through to super.onPause()"));
        }
        this.f789a.g(false);
    }

    public final void m(ClassLoader classLoader) {
        tm0 tm0Var = this.c;
        Bundle bundle = tm0Var.d;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        tm0Var.e = tm0Var.d.getSparseParcelableArray("android:view_state");
        tm0Var.f = tm0Var.d.getBundle("android:view_registry_state");
        tm0Var.k = tm0Var.d.getString("android:target_state");
        if (tm0Var.k != null) {
            tm0Var.l = tm0Var.d.getInt("android:target_req_state", 0);
        }
        Boolean bool = tm0Var.g;
        if (bool != null) {
            tm0Var.J = bool.booleanValue();
            tm0Var.g = null;
        } else {
            tm0Var.J = tm0Var.d.getBoolean("android:user_visible_hint", true);
        }
        if (tm0Var.J) {
            return;
        }
        tm0Var.I = true;
    }

    public final void n() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        tm0 tm0Var = this.c;
        if (isLoggable) {
            Log.d("FragmentManager", "moveto RESUMED: " + tm0Var);
        }
        rm0 rm0Var = tm0Var.K;
        View view = rm0Var == null ? null : rm0Var.o;
        if (view != null) {
            if (view != tm0Var.H) {
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    if (parent != tm0Var.H) {
                    }
                }
            }
            boolean requestFocus = view.requestFocus();
            if (Log.isLoggable("FragmentManager", 2)) {
                StringBuilder sb = new StringBuilder("requestFocus: Restoring focused view ");
                sb.append(view);
                sb.append(" ");
                sb.append(requestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(tm0Var);
                sb.append(" resulting in focused view ");
                sb.append(tm0Var.H.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        tm0Var.c().o = null;
        tm0Var.w.H();
        tm0Var.w.u(true);
        tm0Var.c = 7;
        tm0Var.F = false;
        tm0Var.z();
        if (!tm0Var.F) {
            throw new fm1(dl1.g("Fragment ", tm0Var, " did not call through to super.onResume()"));
        }
        androidx.lifecycle.a aVar = tm0Var.Q;
        dy0 dy0Var = dy0.ON_RESUME;
        aVar.e(dy0Var);
        if (tm0Var.H != null) {
            tm0Var.R.d.e(dy0Var);
        }
        po0 po0Var = tm0Var.w;
        po0Var.B = false;
        po0Var.C = false;
        po0Var.I.i = false;
        po0Var.p(7);
        this.f789a.j(false);
        tm0Var.d = null;
        tm0Var.e = null;
        tm0Var.f = null;
    }

    public final void o() {
        tm0 tm0Var = this.c;
        if (tm0Var.H == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        tm0Var.H.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            tm0Var.e = sparseArray;
        }
        Bundle bundle = new Bundle();
        tm0Var.R.e.c(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        tm0Var.f = bundle;
    }

    public final void p() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        tm0 tm0Var = this.c;
        if (isLoggable) {
            Log.d("FragmentManager", "moveto STARTED: " + tm0Var);
        }
        tm0Var.w.H();
        tm0Var.w.u(true);
        tm0Var.c = 5;
        tm0Var.F = false;
        tm0Var.B();
        if (!tm0Var.F) {
            throw new fm1(dl1.g("Fragment ", tm0Var, " did not call through to super.onStart()"));
        }
        androidx.lifecycle.a aVar = tm0Var.Q;
        dy0 dy0Var = dy0.ON_START;
        aVar.e(dy0Var);
        if (tm0Var.H != null) {
            tm0Var.R.d.e(dy0Var);
        }
        po0 po0Var = tm0Var.w;
        po0Var.B = false;
        po0Var.C = false;
        po0Var.I.i = false;
        po0Var.p(5);
        this.f789a.l(false);
    }

    public final void q() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        tm0 tm0Var = this.c;
        if (isLoggable) {
            Log.d("FragmentManager", "movefrom STARTED: " + tm0Var);
        }
        po0 po0Var = tm0Var.w;
        po0Var.C = true;
        po0Var.I.i = true;
        po0Var.p(4);
        if (tm0Var.H != null) {
            tm0Var.R.a(dy0.ON_STOP);
        }
        tm0Var.Q.e(dy0.ON_STOP);
        tm0Var.c = 4;
        tm0Var.F = false;
        tm0Var.C();
        if (!tm0Var.F) {
            throw new fm1(dl1.g("Fragment ", tm0Var, " did not call through to super.onStop()"));
        }
        this.f789a.m(false);
    }
}
