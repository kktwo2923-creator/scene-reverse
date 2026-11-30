package a;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.FragmentContainerView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityMain;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class oo0 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public ArrayList F;
    public ArrayList G;
    public ArrayList H;
    public ro0 I;
    public final ym0 J;
    public boolean b;
    public ArrayList d;
    public ArrayList e;
    public androidx.activity.a g;
    public ArrayList k;
    public final Map l;
    public final go0 m;
    public final sn n;
    public final CopyOnWriteArrayList o;
    public int p;
    public wm0 q;
    public q30 r;
    public tm0 s;
    public tm0 t;
    public final io0 u;
    public final go0 v;
    public tf w;
    public tf x;
    public tf y;
    public ArrayDeque z;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f441a = new ArrayList();
    public final rp0 c = new rp0();
    public final fo0 f = new fo0(this);
    public final ho0 h = new ho0(this);
    public final AtomicInteger i = new AtomicInteger();
    public final Map j = Collections.synchronizedMap(new HashMap());

    public oo0() {
        Collections.synchronizedMap(new HashMap());
        this.l = Collections.synchronizedMap(new HashMap());
        this.m = new go0(this, 2);
        this.n = new sn(this);
        this.o = new CopyOnWriteArrayList();
        this.p = -1;
        this.u = new io0(this);
        int i = 3;
        this.v = new go0(this, i);
        this.z = new ArrayDeque();
        this.J = new ym0(i, this);
    }

    public static boolean C(tm0 tm0Var) {
        tm0Var.getClass();
        Iterator it = tm0Var.w.c.e().iterator();
        boolean z = false;
        while (it.hasNext()) {
            tm0 tm0Var2 = (tm0) it.next();
            if (tm0Var2 != null) {
                z = C(tm0Var2);
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean D(tm0 tm0Var) {
        if (tm0Var == null) {
            return true;
        }
        return tm0Var.E && (tm0Var.u == null || D(tm0Var.x));
    }

    public static boolean E(tm0 tm0Var) {
        if (tm0Var == null) {
            return true;
        }
        oo0 oo0Var = tm0Var.u;
        return tm0Var.equals(oo0Var.t) && E(oo0Var.s);
    }

    public static void T(tm0 tm0Var) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "show: " + tm0Var);
        }
        if (tm0Var.B) {
            tm0Var.B = false;
            tm0Var.L = !tm0Var.L;
        }
    }

    public final go0 A() {
        tm0 tm0Var = this.s;
        return tm0Var != null ? tm0Var.u.A() : this.v;
    }

    public final void B(tm0 tm0Var) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "hide: " + tm0Var);
        }
        if (tm0Var.B) {
            return;
        }
        tm0Var.B = true;
        tm0Var.L = true ^ tm0Var.L;
        S(tm0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0094, code lost:
    
        if (r1 != 5) goto L118;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01db A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F(int i, tm0 tm0Var) {
        int i2;
        int i3;
        ViewGroup viewGroup;
        View view;
        String str = tm0Var.h;
        rp0 rp0Var = this.c;
        androidx.fragment.app.a aVar = (androidx.fragment.app.a) rp0Var.b.get(str);
        sn snVar = this.n;
        int i4 = 1;
        if (aVar == null) {
            aVar = new androidx.fragment.app.a(snVar, rp0Var, tm0Var);
            aVar.e = 1;
        }
        androidx.fragment.app.a aVar2 = aVar;
        int min = Math.min((tm0Var.p && tm0Var.q && tm0Var.c == 2) ? Math.max(i, 2) : i, aVar2.d());
        int i5 = tm0Var.c;
        Map map = this.l;
        an0 an0Var = null;
        if (i5 <= min) {
            if (i5 < min && !map.isEmpty()) {
                Map map2 = this.l;
                HashSet hashSet = (HashSet) map2.get(tm0Var);
                if (hashSet != null) {
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        ((iu) it.next()).a();
                    }
                    hashSet.clear();
                    tm0Var.G();
                    snVar.o(false);
                    tm0Var.G = null;
                    tm0Var.H = null;
                    tm0Var.R = null;
                    tm0Var.S.e(null);
                    tm0Var.q = false;
                    map2.remove(tm0Var);
                }
            }
            int i6 = tm0Var.c;
            if (i6 != -1) {
                if (i6 != 0) {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            if (i6 != 4) {
                            }
                            if (min > 4) {
                                aVar2.p();
                            }
                            if (min > 5) {
                                aVar2.n();
                            }
                        }
                        if (min > 2) {
                            aVar2.a();
                        }
                        if (min > 4) {
                        }
                        if (min > 5) {
                        }
                    }
                    if (min > -1) {
                        aVar2.j();
                    }
                    if (min > 1) {
                        aVar2.f();
                    }
                    if (min > 2) {
                    }
                    if (min > 4) {
                    }
                    if (min > 5) {
                    }
                }
            } else if (min > -1) {
                aVar2.c();
            }
            if (min > 0) {
                aVar2.e();
            }
            if (min > -1) {
            }
            if (min > 1) {
            }
            if (min > 2) {
            }
            if (min > 4) {
            }
            if (min > 5) {
            }
        } else if (i5 > min) {
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 != 2) {
                        if (i5 != 4) {
                            if (i5 != 5) {
                                if (i5 == 7) {
                                    if (min < 7) {
                                        aVar2.l();
                                    }
                                }
                            }
                            if (min < 5) {
                                aVar2.q();
                            }
                        }
                        if (min < 4) {
                            if (Log.isLoggable("FragmentManager", 3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + tm0Var);
                            }
                            if (tm0Var.H != null && (!this.q.Z.isFinishing()) && tm0Var.e == null) {
                                aVar2.o();
                            }
                        }
                    }
                    if (min < 2) {
                        View view2 = tm0Var.H;
                        if (view2 != null && (viewGroup = tm0Var.G) != null) {
                            viewGroup.endViewTransition(view2);
                            tm0Var.H.clearAnimation();
                            if (!tm0Var.o()) {
                                if (this.p > -1 && !this.D && tm0Var.H.getVisibility() == 0 && tm0Var.M >= 0.0f) {
                                    Context context = this.q.W;
                                    rm0 rm0Var = tm0Var.K;
                                    an0Var = xk1.F0(context, tm0Var, false, rm0Var == null ? false : rm0Var.c);
                                }
                                tm0Var.M = 0.0f;
                                ViewGroup viewGroup2 = tm0Var.G;
                                View view3 = tm0Var.H;
                                if (an0Var != null) {
                                    viewGroup2.startViewTransition(view3);
                                    iu iuVar = new iu();
                                    iuVar.b(new y1(i4, tm0Var));
                                    go0 go0Var = this.m;
                                    go0Var.d(tm0Var, iuVar);
                                    Animation animation = an0Var.f26a;
                                    if (animation != null) {
                                        bn0 bn0Var = new bn0(animation, viewGroup2, view3);
                                        tm0Var.c().f513a = tm0Var.H;
                                        bn0Var.setAnimationListener(new l40(viewGroup2, tm0Var, go0Var, iuVar));
                                        tm0Var.H.startAnimation(bn0Var);
                                    } else {
                                        rm0 c = tm0Var.c();
                                        Animator animator = an0Var.b;
                                        c.b = animator;
                                        view = view3;
                                        animator.addListener(new zm0(viewGroup2, view3, tm0Var, go0Var, iuVar));
                                        animator.setTarget(tm0Var.H);
                                        animator.start();
                                        viewGroup2.removeView(view);
                                        if (Log.isLoggable("FragmentManager", 2)) {
                                            Log.v("FragmentManager", "Removing view " + view + " for fragment " + tm0Var + " from container " + viewGroup2);
                                        }
                                        if (viewGroup2 != tm0Var.G) {
                                            return;
                                        }
                                    }
                                }
                                view = view3;
                                viewGroup2.removeView(view);
                                if (Log.isLoggable("FragmentManager", 2)) {
                                }
                                if (viewGroup2 != tm0Var.G) {
                                }
                            }
                        }
                        if (map.get(tm0Var) == null) {
                            aVar2.h();
                        }
                        i3 = 1;
                        if (min < i3) {
                            if (map.get(tm0Var) != null) {
                                i2 = i3;
                                if (i2 < 0) {
                                    aVar2.i();
                                }
                                min = i2;
                            } else {
                                aVar2.g();
                            }
                        }
                    }
                }
                i3 = 1;
                if (min < i3) {
                }
            }
            i2 = min;
            if (i2 < 0) {
            }
            min = i2;
        }
        if (tm0Var.c != min) {
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "moveToState: Fragment state for " + tm0Var + " not updated inline; expected state " + min + " found " + tm0Var.c);
            }
            tm0Var.c = min;
        }
    }

    public final void G(int i, boolean z) {
        HashMap hashMap;
        wm0 wm0Var;
        if (this.q == null && i != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z || i != this.p) {
            this.p = i;
            rp0 rp0Var = this.c;
            Iterator it = rp0Var.f515a.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                hashMap = rp0Var.b;
                if (!hasNext) {
                    break;
                }
                androidx.fragment.app.a aVar = (androidx.fragment.app.a) hashMap.get(((tm0) it.next()).h);
                if (aVar != null) {
                    aVar.k();
                }
            }
            for (androidx.fragment.app.a aVar2 : hashMap.values()) {
                if (aVar2 != null) {
                    aVar2.k();
                    tm0 tm0Var = aVar2.c;
                    if (tm0Var.o && tm0Var.t <= 0) {
                        rp0Var.h(aVar2);
                    }
                }
            }
            U();
            if (this.A && (wm0Var = this.q) != null && this.p == 7) {
                wm0Var.Z.supportInvalidateOptionsMenu();
                this.A = false;
            }
        }
    }

    public final void H() {
        if (this.q == null) {
            return;
        }
        this.B = false;
        this.C = false;
        this.I.i = false;
        for (tm0 tm0Var : this.c.f()) {
            if (tm0Var != null) {
                tm0Var.w.H();
            }
        }
    }

    public final boolean I() {
        u(false);
        t(true);
        tm0 tm0Var = this.t;
        if (tm0Var != null && tm0Var.e().I()) {
            return true;
        }
        boolean J = J(this.F, this.G, -1, 0);
        if (J) {
            this.b = true;
            try {
                L(this.F, this.G);
            } finally {
                d();
            }
        }
        V();
        q();
        this.c.b.values().removeAll(Collections.singleton(null));
        return J;
    }

    public final boolean J(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        int i3;
        gr grVar;
        ArrayList arrayList3 = this.d;
        if (arrayList3 == null) {
            return false;
        }
        if (i >= 0 || (i2 & 1) != 0) {
            if (i >= 0) {
                i3 = arrayList3.size() - 1;
                while (i3 >= 0) {
                    gr grVar2 = (gr) this.d.get(i3);
                    if (i >= 0 && i == grVar2.r) {
                        break;
                    }
                    i3--;
                }
                if (i3 < 0) {
                    return false;
                }
                if ((i2 & 1) != 0) {
                    do {
                        i3--;
                        if (i3 < 0) {
                            break;
                        }
                        grVar = (gr) this.d.get(i3);
                        if (i < 0) {
                            break;
                        }
                    } while (i == grVar.r);
                }
            } else {
                i3 = -1;
            }
            if (i3 == this.d.size() - 1) {
                return false;
            }
            for (int size = this.d.size() - 1; size > i3; size--) {
                arrayList.add(this.d.remove(size));
                arrayList2.add(Boolean.TRUE);
            }
        } else {
            int size2 = arrayList3.size() - 1;
            if (size2 < 0) {
                return false;
            }
            arrayList.add(this.d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void K(tm0 tm0Var) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "remove: " + tm0Var + " nesting=" + tm0Var.t);
        }
        boolean z = !(tm0Var.t > 0);
        if (!tm0Var.C || z) {
            rp0 rp0Var = this.c;
            synchronized (rp0Var.f515a) {
                rp0Var.f515a.remove(tm0Var);
            }
            tm0Var.n = false;
            if (C(tm0Var)) {
                this.A = true;
            }
            tm0Var.o = true;
            S(tm0Var);
        }
    }

    public final void L(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((gr) arrayList.get(i)).o) {
                if (i2 != i) {
                    v(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((gr) arrayList.get(i2)).o) {
                        i2++;
                    }
                }
                v(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            v(arrayList, arrayList2, i2, size);
        }
    }

    public final void M(Parcelable parcelable) {
        int i;
        sn snVar;
        int i2;
        androidx.fragment.app.a aVar;
        if (parcelable == null) {
            return;
        }
        qo0 qo0Var = (qo0) parcelable;
        if (qo0Var.c == null) {
            return;
        }
        rp0 rp0Var = this.c;
        rp0Var.b.clear();
        Iterator it = qo0Var.c.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            i = 2;
            snVar = this.n;
            if (!hasNext) {
                break;
            }
            qp0 qp0Var = (qp0) it.next();
            if (qp0Var != null) {
                tm0 tm0Var = (tm0) this.I.d.get(qp0Var.d);
                if (tm0Var != null) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + tm0Var);
                    }
                    aVar = new androidx.fragment.app.a(snVar, rp0Var, tm0Var, qp0Var);
                } else {
                    aVar = new androidx.fragment.app.a(this.n, this.c, this.q.W.getClassLoader(), z(), qp0Var);
                }
                tm0 tm0Var2 = aVar.c;
                tm0Var2.u = this;
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + tm0Var2.h + "): " + tm0Var2);
                }
                aVar.m(this.q.W.getClassLoader());
                rp0Var.g(aVar);
                aVar.e = this.p;
            }
        }
        ro0 ro0Var = this.I;
        ro0Var.getClass();
        Iterator it2 = new ArrayList(ro0Var.d.values()).iterator();
        while (it2.hasNext()) {
            tm0 tm0Var3 = (tm0) it2.next();
            if (!(rp0Var.b.get(tm0Var3.h) != null)) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + tm0Var3 + " that was not found in the set of active Fragments " + qo0Var.c);
                }
                this.I.c(tm0Var3);
                tm0Var3.u = this;
                androidx.fragment.app.a aVar2 = new androidx.fragment.app.a(snVar, rp0Var, tm0Var3);
                aVar2.e = 1;
                aVar2.k();
                tm0Var3.o = true;
                aVar2.k();
            }
        }
        ArrayList<String> arrayList = qo0Var.d;
        rp0Var.f515a.clear();
        if (arrayList != null) {
            for (String str : arrayList) {
                tm0 b = rp0Var.b(str);
                if (b == null) {
                    throw new IllegalStateException(dl1.i("No instantiated fragment for (", str, ")"));
                }
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + b);
                }
                rp0Var.a(b);
            }
        }
        tm0 tm0Var4 = null;
        if (qo0Var.e != null) {
            this.d = new ArrayList(qo0Var.e.length);
            int i3 = 0;
            while (true) {
                hr[] hrVarArr = qo0Var.e;
                if (i3 >= hrVarArr.length) {
                    break;
                }
                hr hrVar = hrVarArr[i3];
                hrVar.getClass();
                gr grVar = new gr(this);
                int i4 = 0;
                int i5 = 0;
                while (true) {
                    int[] iArr = hrVar.c;
                    if (i4 >= iArr.length) {
                        break;
                    }
                    sp0 sp0Var = new sp0();
                    int i6 = i4 + 1;
                    sp0Var.f555a = iArr[i4];
                    if (Log.isLoggable("FragmentManager", i)) {
                        Log.v("FragmentManager", "Instantiate " + grVar + " op #" + i5 + " base fragment #" + iArr[i6]);
                    }
                    String str2 = (String) hrVar.d.get(i5);
                    if (str2 != null) {
                        sp0Var.b = rp0Var.b(str2);
                    } else {
                        sp0Var.b = tm0Var4;
                    }
                    sp0Var.g = ey0.values()[hrVar.e[i5]];
                    sp0Var.h = ey0.values()[hrVar.f[i5]];
                    int i7 = iArr[i6];
                    sp0Var.c = i7;
                    int i8 = iArr[i4 + 2];
                    sp0Var.d = i8;
                    int i9 = i4 + 4;
                    int i10 = iArr[i4 + 3];
                    sp0Var.e = i10;
                    i4 += 5;
                    int i11 = iArr[i9];
                    sp0Var.f = i11;
                    grVar.b = i7;
                    grVar.c = i8;
                    grVar.d = i10;
                    grVar.e = i11;
                    grVar.b(sp0Var);
                    i5++;
                    tm0Var4 = null;
                    i = 2;
                }
                grVar.f = hrVar.g;
                grVar.h = hrVar.h;
                grVar.r = hrVar.i;
                grVar.g = true;
                grVar.i = hrVar.j;
                grVar.j = hrVar.k;
                grVar.k = hrVar.l;
                grVar.l = hrVar.m;
                grVar.m = hrVar.n;
                grVar.n = hrVar.o;
                grVar.o = hrVar.p;
                grVar.c(1);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i3 + " (index " + grVar.r + "): " + grVar);
                    PrintWriter printWriter = new PrintWriter(new o01());
                    grVar.f("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(grVar);
                i3++;
                i = 2;
                tm0Var4 = null;
            }
            i2 = 0;
        } else {
            i2 = 0;
            this.d = null;
        }
        this.i.set(qo0Var.f);
        String str3 = qo0Var.g;
        if (str3 != null) {
            tm0 b2 = rp0Var.b(str3);
            this.t = b2;
            n(b2);
        }
        ArrayList arrayList2 = qo0Var.h;
        if (arrayList2 != null) {
            while (i2 < arrayList2.size()) {
                Bundle bundle = (Bundle) qo0Var.i.get(i2);
                bundle.setClassLoader(this.q.W.getClassLoader());
                this.j.put(arrayList2.get(i2), bundle);
                i2++;
            }
        }
        this.z = new ArrayDeque(qo0Var.j);
    }

    public final qo0 N() {
        int i;
        ArrayList arrayList;
        hr[] hrVarArr;
        int size;
        Iterator it = e().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ll1 ll1Var = (ll1) it.next();
            if (ll1Var.e) {
                ll1Var.e = false;
                ll1Var.c();
            }
        }
        Iterator it2 = e().iterator();
        while (it2.hasNext()) {
            ((ll1) it2.next()).e();
        }
        u(true);
        this.B = true;
        this.I.i = true;
        rp0 rp0Var = this.c;
        rp0Var.getClass();
        HashMap hashMap = rp0Var.b;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it3 = hashMap.values().iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            androidx.fragment.app.a aVar = (androidx.fragment.app.a) it3.next();
            if (aVar != null) {
                tm0 tm0Var = aVar.c;
                qp0 qp0Var = new qp0(tm0Var);
                if (tm0Var.c <= -1 || qp0Var.o != null) {
                    qp0Var.o = tm0Var.d;
                } else {
                    Bundle bundle = new Bundle();
                    tm0Var.A(bundle);
                    tm0Var.T.c(bundle);
                    qo0 N = tm0Var.w.N();
                    if (N != null) {
                        bundle.putParcelable("android:support:fragments", N);
                    }
                    aVar.f789a.k(false);
                    Bundle bundle2 = bundle.isEmpty() ? null : bundle;
                    if (tm0Var.H != null) {
                        aVar.o();
                    }
                    if (tm0Var.e != null) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putSparseParcelableArray("android:view_state", tm0Var.e);
                    }
                    if (tm0Var.f != null) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putBundle("android:view_registry_state", tm0Var.f);
                    }
                    if (!tm0Var.J) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putBoolean("android:user_visible_hint", tm0Var.J);
                    }
                    qp0Var.o = bundle2;
                    if (tm0Var.k != null) {
                        if (bundle2 == null) {
                            qp0Var.o = new Bundle();
                        }
                        qp0Var.o.putString("android:target_state", tm0Var.k);
                        int i2 = tm0Var.l;
                        if (i2 != 0) {
                            qp0Var.o.putInt("android:target_req_state", i2);
                        }
                    }
                }
                arrayList2.add(qp0Var);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Saved state of " + tm0Var + ": " + qp0Var.o);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        rp0 rp0Var2 = this.c;
        synchronized (rp0Var2.f515a) {
            try {
                if (rp0Var2.f515a.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(rp0Var2.f515a.size());
                    Iterator it4 = rp0Var2.f515a.iterator();
                    while (it4.hasNext()) {
                        tm0 tm0Var2 = (tm0) it4.next();
                        arrayList.add(tm0Var2.h);
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + tm0Var2.h + "): " + tm0Var2);
                        }
                    }
                }
            } finally {
            }
        }
        ArrayList arrayList3 = this.d;
        if (arrayList3 == null || (size = arrayList3.size()) <= 0) {
            hrVarArr = null;
        } else {
            hrVarArr = new hr[size];
            for (i = 0; i < size; i++) {
                hrVarArr[i] = new hr((gr) this.d.get(i));
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i + ": " + this.d.get(i));
                }
            }
        }
        qo0 qo0Var = new qo0();
        qo0Var.g = null;
        ArrayList arrayList4 = new ArrayList();
        qo0Var.h = arrayList4;
        ArrayList arrayList5 = new ArrayList();
        qo0Var.i = arrayList5;
        qo0Var.c = arrayList2;
        qo0Var.d = arrayList;
        qo0Var.e = hrVarArr;
        qo0Var.f = this.i.get();
        tm0 tm0Var3 = this.t;
        if (tm0Var3 != null) {
            qo0Var.g = tm0Var3.h;
        }
        arrayList4.addAll(this.j.keySet());
        arrayList5.addAll(this.j.values());
        qo0Var.j = new ArrayList(this.z);
        return qo0Var;
    }

    public final void O() {
        synchronized (this.f441a) {
            try {
                if (this.f441a.size() == 1) {
                    this.q.X.removeCallbacks(this.J);
                    this.q.X.post(this.J);
                    V();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void P(tm0 tm0Var, boolean z) {
        ViewGroup y = y(tm0Var);
        if (y == null || !(y instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) y).setDrawDisappearingViewsLast(!z);
    }

    public final void Q(tm0 tm0Var, ey0 ey0Var) {
        if (tm0Var.equals(this.c.b(tm0Var.h)) && (tm0Var.v == null || tm0Var.u == this)) {
            tm0Var.P = ey0Var;
            return;
        }
        throw new IllegalArgumentException("Fragment " + tm0Var + " is not an active fragment of FragmentManager " + this);
    }

    public final void R(tm0 tm0Var) {
        if (tm0Var != null) {
            if (!tm0Var.equals(this.c.b(tm0Var.h)) || (tm0Var.v != null && tm0Var.u != this)) {
                throw new IllegalArgumentException("Fragment " + tm0Var + " is not an active fragment of FragmentManager " + this);
            }
        }
        tm0 tm0Var2 = this.t;
        this.t = tm0Var;
        n(tm0Var2);
        n(this.t);
    }

    public final void S(tm0 tm0Var) {
        ViewGroup y = y(tm0Var);
        if (y != null) {
            rm0 rm0Var = tm0Var.K;
            if ((rm0Var == null ? 0 : rm0Var.g) + (rm0Var == null ? 0 : rm0Var.f) + (rm0Var == null ? 0 : rm0Var.e) + (rm0Var == null ? 0 : rm0Var.d) > 0) {
                if (y.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    y.setTag(R.id.visible_removing_fragment_view_tag, tm0Var);
                }
                tm0 tm0Var2 = (tm0) y.getTag(R.id.visible_removing_fragment_view_tag);
                rm0 rm0Var2 = tm0Var.K;
                boolean z = rm0Var2 != null ? rm0Var2.c : false;
                if (tm0Var2.K == null) {
                    return;
                }
                tm0Var2.c().c = z;
            }
        }
    }

    public final void U() {
        Iterator it = this.c.d().iterator();
        while (it.hasNext()) {
            androidx.fragment.app.a aVar = (androidx.fragment.app.a) it.next();
            tm0 tm0Var = aVar.c;
            if (tm0Var.I) {
                if (this.b) {
                    this.E = true;
                } else {
                    tm0Var.I = false;
                    aVar.k();
                }
            }
        }
    }

    public final void V() {
        synchronized (this.f441a) {
            try {
                if (!this.f441a.isEmpty()) {
                    this.h.b(true);
                    return;
                }
                ho0 ho0Var = this.h;
                ArrayList arrayList = this.d;
                ho0Var.b(arrayList != null && arrayList.size() > 0 && E(this.s));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final androidx.fragment.app.a a(tm0 tm0Var) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "add: " + tm0Var);
        }
        androidx.fragment.app.a f = f(tm0Var);
        tm0Var.u = this;
        rp0 rp0Var = this.c;
        rp0Var.g(f);
        if (!tm0Var.C) {
            rp0Var.a(tm0Var);
            tm0Var.o = false;
            if (tm0Var.H == null) {
                tm0Var.L = false;
            }
            if (C(tm0Var)) {
                this.A = true;
            }
        }
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(wm0 wm0Var, q30 q30Var, tm0 tm0Var) {
        if (this.q != null) {
            throw new IllegalStateException("Already attached");
        }
        this.q = wm0Var;
        this.r = q30Var;
        this.s = tm0Var;
        CopyOnWriteArrayList copyOnWriteArrayList = this.o;
        if (tm0Var != 0) {
            copyOnWriteArrayList.add(new jo0(tm0Var));
        } else if (wm0Var instanceof uo0) {
            copyOnWriteArrayList.add(wm0Var);
        }
        if (this.s != null) {
            V();
        }
        if (wm0Var instanceof f61) {
            androidx.activity.a onBackPressedDispatcher = wm0Var.Z.getOnBackPressedDispatcher();
            this.g = onBackPressedDispatcher;
            onBackPressedDispatcher.a(tm0Var != 0 ? tm0Var : wm0Var, this.h);
        }
        int i = 0;
        if (tm0Var != 0) {
            ro0 ro0Var = tm0Var.u.I;
            HashMap hashMap = ro0Var.e;
            ro0 ro0Var2 = (ro0) hashMap.get(tm0Var.h);
            if (ro0Var2 == null) {
                ro0Var2 = new ro0(ro0Var.g);
                hashMap.put(tm0Var.h, ro0Var2);
            }
            this.I = ro0Var2;
        } else if (wm0Var instanceof nu1) {
            ql qlVar = new ql(wm0Var.Z.getViewModelStore(), ro0.j, 0);
            String canonicalName = ro0.class.getCanonicalName();
            if (canonicalName == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            this.I = (ro0) qlVar.f(ro0.class, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
        } else {
            this.I = new ro0(false);
        }
        ro0 ro0Var3 = this.I;
        int i2 = 1;
        ro0Var3.i = this.B || this.C;
        this.c.c = ro0Var3;
        wm0 wm0Var2 = this.q;
        if (wm0Var2 instanceof wf) {
            androidx.activity.result.a activityResultRegistry = wm0Var2.Z.getActivityResultRegistry();
            String h = dl1.h("FragmentManager:", tm0Var != 0 ? dl1.k(new StringBuilder(), tm0Var.h, ":") : "");
            this.w = activityResultRegistry.c(wk1.e(h, "StartActivityForResult"), new rf(), new go0(this, 4));
            this.x = activityResultRegistry.c(wk1.e(h, "StartIntentSenderForResult"), new ko0(), new go0(this, i));
            this.y = activityResultRegistry.c(wk1.e(h, "RequestPermissions"), new qf(), new go0(this, i2));
        }
    }

    public final void c(tm0 tm0Var) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "attach: " + tm0Var);
        }
        if (tm0Var.C) {
            tm0Var.C = false;
            if (tm0Var.n) {
                return;
            }
            this.c.a(tm0Var);
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "add from attach: " + tm0Var);
            }
            if (C(tm0Var)) {
                this.A = true;
            }
        }
    }

    public final void d() {
        this.b = false;
        this.G.clear();
        this.F.clear();
    }

    public final HashSet e() {
        HashSet hashSet = new HashSet();
        Iterator it = this.c.d().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((androidx.fragment.app.a) it.next()).c.G;
            if (viewGroup != null) {
                hashSet.add(ll1.f(viewGroup, A()));
            }
        }
        return hashSet;
    }

    public final androidx.fragment.app.a f(tm0 tm0Var) {
        String str = tm0Var.h;
        rp0 rp0Var = this.c;
        androidx.fragment.app.a aVar = (androidx.fragment.app.a) rp0Var.b.get(str);
        if (aVar != null) {
            return aVar;
        }
        androidx.fragment.app.a aVar2 = new androidx.fragment.app.a(this.n, rp0Var, tm0Var);
        aVar2.m(this.q.W.getClassLoader());
        aVar2.e = this.p;
        return aVar2;
    }

    public final void g(tm0 tm0Var) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "detach: " + tm0Var);
        }
        if (tm0Var.C) {
            return;
        }
        tm0Var.C = true;
        if (tm0Var.n) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "remove from detach: " + tm0Var);
            }
            rp0 rp0Var = this.c;
            synchronized (rp0Var.f515a) {
                rp0Var.f515a.remove(tm0Var);
            }
            tm0Var.n = false;
            if (C(tm0Var)) {
                this.A = true;
            }
            S(tm0Var);
        }
    }

    public final void h(Configuration configuration) {
        for (tm0 tm0Var : this.c.f()) {
            if (tm0Var != null) {
                tm0Var.onConfigurationChanged(configuration);
                tm0Var.w.h(configuration);
            }
        }
    }

    public final boolean i() {
        if (this.p < 1) {
            return false;
        }
        for (tm0 tm0Var : this.c.f()) {
            if (tm0Var != null && !tm0Var.B && tm0Var.w.i()) {
                return true;
            }
        }
        return false;
    }

    public final boolean j() {
        if (this.p < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (tm0 tm0Var : this.c.f()) {
            if (tm0Var != null && D(tm0Var) && !tm0Var.B && tm0Var.w.j()) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(tm0Var);
                z = true;
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                tm0 tm0Var2 = (tm0) this.e.get(i);
                if (arrayList == null || !arrayList.contains(tm0Var2)) {
                    tm0Var2.getClass();
                }
            }
        }
        this.e = arrayList;
        return z;
    }

    public final void k() {
        this.D = true;
        u(true);
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((ll1) it.next()).e();
        }
        p(-1);
        this.q = null;
        this.r = null;
        this.s = null;
        if (this.g != null) {
            Iterator it2 = this.h.b.iterator();
            while (it2.hasNext()) {
                ((eu) it2.next()).cancel();
            }
            this.g = null;
        }
        tf tfVar = this.w;
        if (tfVar != null) {
            int i = tfVar.f583a;
            String str = tfVar.b;
            androidx.activity.result.a aVar = tfVar.d;
            switch (i) {
                case ShellHandlerBase.EVENT_START /* 0 */:
                    aVar.f(str);
                    break;
                default:
                    aVar.f(str);
                    break;
            }
            tf tfVar2 = this.x;
            int i2 = tfVar2.f583a;
            String str2 = tfVar2.b;
            androidx.activity.result.a aVar2 = tfVar2.d;
            switch (i2) {
                case ShellHandlerBase.EVENT_START /* 0 */:
                    aVar2.f(str2);
                    break;
                default:
                    aVar2.f(str2);
                    break;
            }
            tf tfVar3 = this.y;
            int i3 = tfVar3.f583a;
            String str3 = tfVar3.b;
            androidx.activity.result.a aVar3 = tfVar3.d;
            switch (i3) {
                case ShellHandlerBase.EVENT_START /* 0 */:
                    aVar3.f(str3);
                    break;
                default:
                    aVar3.f(str3);
                    break;
            }
        }
    }

    public final boolean l() {
        if (this.p < 1) {
            return false;
        }
        for (tm0 tm0Var : this.c.f()) {
            if (tm0Var != null && !tm0Var.B && tm0Var.w.l()) {
                return true;
            }
        }
        return false;
    }

    public final void m() {
        if (this.p < 1) {
            return;
        }
        for (tm0 tm0Var : this.c.f()) {
            if (tm0Var != null && !tm0Var.B) {
                tm0Var.w.m();
            }
        }
    }

    public final void n(tm0 tm0Var) {
        if (tm0Var != null) {
            if (tm0Var.equals(this.c.b(tm0Var.h))) {
                tm0Var.u.getClass();
                boolean E = E(tm0Var);
                Boolean bool = tm0Var.m;
                if (bool == null || bool.booleanValue() != E) {
                    tm0Var.m = Boolean.valueOf(E);
                    po0 po0Var = tm0Var.w;
                    po0Var.V();
                    po0Var.n(po0Var.t);
                }
            }
        }
    }

    public final boolean o() {
        boolean z = false;
        if (this.p < 1) {
            return false;
        }
        for (tm0 tm0Var : this.c.f()) {
            if (tm0Var != null && D(tm0Var) && tm0Var.K()) {
                z = true;
            }
        }
        return z;
    }

    public final void p(int i) {
        try {
            this.b = true;
            for (androidx.fragment.app.a aVar : this.c.b.values()) {
                if (aVar != null) {
                    aVar.e = i;
                }
            }
            G(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((ll1) it.next()).e();
            }
            this.b = false;
            u(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public final void q() {
        if (this.E) {
            this.E = false;
            U();
        }
    }

    public final void r(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String e = wk1.e(str, "    ");
        rp0 rp0Var = this.c;
        rp0Var.getClass();
        String str2 = str + "    ";
        HashMap hashMap = rp0Var.b;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (androidx.fragment.app.a aVar : hashMap.values()) {
                printWriter.print(str);
                if (aVar != null) {
                    tm0 tm0Var = aVar.c;
                    printWriter.println(tm0Var);
                    tm0Var.b(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList arrayList = rp0Var.f515a;
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size3; i++) {
                tm0 tm0Var2 = (tm0) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(tm0Var2.toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size2; i2++) {
                tm0 tm0Var3 = (tm0) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(tm0Var3.toString());
            }
        }
        ArrayList arrayList3 = this.d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size; i3++) {
                gr grVar = (gr) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(grVar.toString());
                grVar.f(e, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.i.get());
        synchronized (this.f441a) {
            try {
                int size4 = this.f441a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj = (mo0) this.f441a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.q);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.r);
        if (this.s != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.s);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.p);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.B);
        printWriter.print(" mStopped=");
        printWriter.print(this.C);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.D);
        if (this.A) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.A);
        }
    }

    public final void s(mo0 mo0Var, boolean z) {
        if (!z) {
            if (this.q == null) {
                if (!this.D) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (this.B || this.C) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f441a) {
            try {
                if (this.q == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f441a.add(mo0Var);
                    O();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void t(boolean z) {
        if (this.b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.q == null) {
            if (!this.D) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.q.X.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z && (this.B || this.C)) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.F == null) {
            this.F = new ArrayList();
            this.G = new ArrayList();
        }
        this.b = false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        tm0 tm0Var = this.s;
        if (tm0Var != null) {
            sb.append(tm0Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.s)));
            sb.append("}");
        } else {
            wm0 wm0Var = this.q;
            if (wm0Var != null) {
                sb.append(wm0Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.q)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final boolean u(boolean z) {
        t(z);
        boolean z2 = false;
        while (true) {
            ArrayList arrayList = this.F;
            ArrayList arrayList2 = this.G;
            synchronized (this.f441a) {
                try {
                    if (this.f441a.isEmpty()) {
                        break;
                    }
                    int size = this.f441a.size();
                    boolean z3 = false;
                    for (int i = 0; i < size; i++) {
                        z3 |= ((mo0) this.f441a.get(i)).a(arrayList, arrayList2);
                    }
                    this.f441a.clear();
                    this.q.X.removeCallbacks(this.J);
                    if (!z3) {
                        break;
                    }
                    z2 = true;
                    this.b = true;
                    try {
                        L(this.F, this.G);
                    } finally {
                        d();
                    }
                } finally {
                }
            }
        }
        V();
        q();
        this.c.b.values().removeAll(Collections.singleton(null));
        return z2;
    }

    public final void v(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        ViewGroup viewGroup;
        rp0 rp0Var;
        rp0 rp0Var2;
        rp0 rp0Var3;
        int i3;
        int i4;
        ArrayList arrayList3 = arrayList2;
        boolean z = ((gr) arrayList.get(i)).o;
        ArrayList arrayList4 = this.H;
        if (arrayList4 == null) {
            this.H = new ArrayList();
        } else {
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.H;
        rp0 rp0Var4 = this.c;
        arrayList5.addAll(rp0Var4.f());
        tm0 tm0Var = this.t;
        int i5 = i;
        boolean z2 = false;
        while (true) {
            int i6 = 1;
            if (i5 >= i2) {
                rp0 rp0Var5 = rp0Var4;
                this.H.clear();
                if (!z && this.p >= 1) {
                    for (int i7 = i; i7 < i2; i7++) {
                        Iterator it = ((gr) arrayList.get(i7)).f194a.iterator();
                        while (it.hasNext()) {
                            tm0 tm0Var2 = ((sp0) it.next()).b;
                            if (tm0Var2 == null || tm0Var2.u == null) {
                                rp0Var = rp0Var5;
                            } else {
                                rp0Var = rp0Var5;
                                rp0Var.g(f(tm0Var2));
                            }
                            rp0Var5 = rp0Var;
                        }
                    }
                }
                for (int i8 = i; i8 < i2; i8++) {
                    gr grVar = (gr) arrayList.get(i8);
                    if (((Boolean) arrayList2.get(i8)).booleanValue()) {
                        grVar.c(-1);
                        grVar.h();
                    } else {
                        grVar.c(1);
                        grVar.g();
                    }
                }
                boolean booleanValue = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
                for (int i9 = i; i9 < i2; i9++) {
                    gr grVar2 = (gr) arrayList.get(i9);
                    if (booleanValue) {
                        for (int size = grVar2.f194a.size() - 1; size >= 0; size--) {
                            tm0 tm0Var3 = ((sp0) grVar2.f194a.get(size)).b;
                            if (tm0Var3 != null) {
                                f(tm0Var3).k();
                            }
                        }
                    } else {
                        Iterator it2 = grVar2.f194a.iterator();
                        while (it2.hasNext()) {
                            tm0 tm0Var4 = ((sp0) it2.next()).b;
                            if (tm0Var4 != null) {
                                f(tm0Var4).k();
                            }
                        }
                    }
                }
                G(this.p, true);
                HashSet hashSet = new HashSet();
                for (int i10 = i; i10 < i2; i10++) {
                    Iterator it3 = ((gr) arrayList.get(i10)).f194a.iterator();
                    while (it3.hasNext()) {
                        tm0 tm0Var5 = ((sp0) it3.next()).b;
                        if (tm0Var5 != null && (viewGroup = tm0Var5.G) != null) {
                            hashSet.add(ll1.f(viewGroup, A()));
                        }
                    }
                }
                Iterator it4 = hashSet.iterator();
                while (it4.hasNext()) {
                    ll1 ll1Var = (ll1) it4.next();
                    ll1Var.d = booleanValue;
                    ll1Var.g();
                    ll1Var.c();
                }
                for (int i11 = i; i11 < i2; i11++) {
                    gr grVar3 = (gr) arrayList.get(i11);
                    if (((Boolean) arrayList2.get(i11)).booleanValue() && grVar3.r >= 0) {
                        grVar3.r = -1;
                    }
                    grVar3.getClass();
                }
                if (!z2 || this.k == null) {
                    return;
                }
                for (int i12 = 0; i12 < this.k.size(); i12++) {
                    vb vbVar = (vb) this.k.get(i12);
                    vbVar.getClass();
                    ex0[] ex0VarArr = ActivityMain.i;
                    lr0 lr0Var = vbVar.f640a;
                    xk1.A(lr0Var, "$tmp0");
                    lr0Var.b();
                }
                return;
            }
            gr grVar4 = (gr) arrayList.get(i5);
            if (((Boolean) arrayList3.get(i5)).booleanValue()) {
                rp0Var2 = rp0Var4;
                int i13 = 1;
                ArrayList arrayList6 = this.H;
                int size2 = grVar4.f194a.size() - 1;
                while (size2 >= 0) {
                    sp0 sp0Var = (sp0) grVar4.f194a.get(size2);
                    int i14 = sp0Var.f555a;
                    if (i14 != i13) {
                        if (i14 != 3) {
                            switch (i14) {
                                case 8:
                                    tm0Var = null;
                                    break;
                                case 9:
                                    tm0Var = sp0Var.b;
                                    break;
                                case 10:
                                    sp0Var.h = sp0Var.g;
                                    break;
                            }
                            size2--;
                            i13 = 1;
                        }
                        arrayList6.add(sp0Var.b);
                        size2--;
                        i13 = 1;
                    }
                    arrayList6.remove(sp0Var.b);
                    size2--;
                    i13 = 1;
                }
            } else {
                ArrayList arrayList7 = this.H;
                int i15 = 0;
                while (i15 < grVar4.f194a.size()) {
                    sp0 sp0Var2 = (sp0) grVar4.f194a.get(i15);
                    int i16 = sp0Var2.f555a;
                    if (i16 == i6) {
                        rp0Var3 = rp0Var4;
                        i3 = i6;
                    } else if (i16 != 2) {
                        if (i16 == 3 || i16 == 6) {
                            arrayList7.remove(sp0Var2.b);
                            tm0 tm0Var6 = sp0Var2.b;
                            if (tm0Var6 == tm0Var) {
                                grVar4.f194a.add(i15, new sp0(9, tm0Var6));
                                i15++;
                                rp0Var3 = rp0Var4;
                                i3 = 1;
                                tm0Var = null;
                                i15 += i3;
                                i6 = i3;
                                rp0Var4 = rp0Var3;
                            }
                        } else if (i16 == 7) {
                            rp0Var3 = rp0Var4;
                            i3 = 1;
                        } else if (i16 == 8) {
                            grVar4.f194a.add(i15, new sp0(9, tm0Var));
                            i15++;
                            tm0Var = sp0Var2.b;
                        }
                        rp0Var3 = rp0Var4;
                        i3 = 1;
                        i15 += i3;
                        i6 = i3;
                        rp0Var4 = rp0Var3;
                    } else {
                        tm0 tm0Var7 = sp0Var2.b;
                        int i17 = tm0Var7.z;
                        int size3 = arrayList7.size() - 1;
                        boolean z3 = false;
                        while (size3 >= 0) {
                            tm0 tm0Var8 = (tm0) arrayList7.get(size3);
                            rp0 rp0Var6 = rp0Var4;
                            if (tm0Var8.z != i17) {
                                i4 = i17;
                            } else if (tm0Var8 == tm0Var7) {
                                i4 = i17;
                                z3 = true;
                            } else {
                                if (tm0Var8 == tm0Var) {
                                    i4 = i17;
                                    grVar4.f194a.add(i15, new sp0(9, tm0Var8));
                                    i15++;
                                    tm0Var = null;
                                } else {
                                    i4 = i17;
                                }
                                sp0 sp0Var3 = new sp0(3, tm0Var8);
                                sp0Var3.c = sp0Var2.c;
                                sp0Var3.e = sp0Var2.e;
                                sp0Var3.d = sp0Var2.d;
                                sp0Var3.f = sp0Var2.f;
                                grVar4.f194a.add(i15, sp0Var3);
                                arrayList7.remove(tm0Var8);
                                i15++;
                            }
                            size3--;
                            rp0Var4 = rp0Var6;
                            i17 = i4;
                        }
                        rp0Var3 = rp0Var4;
                        if (z3) {
                            grVar4.f194a.remove(i15);
                            i15--;
                            i3 = 1;
                            i15 += i3;
                            i6 = i3;
                            rp0Var4 = rp0Var3;
                        } else {
                            i3 = 1;
                            sp0Var2.f555a = 1;
                            arrayList7.add(tm0Var7);
                            i15 += i3;
                            i6 = i3;
                            rp0Var4 = rp0Var3;
                        }
                    }
                    arrayList7.add(sp0Var2.b);
                    i15 += i3;
                    i6 = i3;
                    rp0Var4 = rp0Var3;
                }
                rp0Var2 = rp0Var4;
            }
            z2 = z2 || grVar4.g;
            i5++;
            arrayList3 = arrayList2;
            rp0Var4 = rp0Var2;
        }
    }

    public final tm0 w(int i) {
        rp0 rp0Var = this.c;
        ArrayList arrayList = rp0Var.f515a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            tm0 tm0Var = (tm0) arrayList.get(size);
            if (tm0Var != null && tm0Var.y == i) {
                return tm0Var;
            }
        }
        for (androidx.fragment.app.a aVar : rp0Var.b.values()) {
            if (aVar != null) {
                tm0 tm0Var2 = aVar.c;
                if (tm0Var2.y == i) {
                    return tm0Var2;
                }
            }
        }
        return null;
    }

    public final tm0 x(String str) {
        rp0 rp0Var = this.c;
        if (str != null) {
            ArrayList arrayList = rp0Var.f515a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                tm0 tm0Var = (tm0) arrayList.get(size);
                if (tm0Var != null && str.equals(tm0Var.A)) {
                    return tm0Var;
                }
            }
        }
        if (str != null) {
            for (androidx.fragment.app.a aVar : rp0Var.b.values()) {
                if (aVar != null) {
                    tm0 tm0Var2 = aVar.c;
                    if (str.equals(tm0Var2.A)) {
                        return tm0Var2;
                    }
                }
            }
        } else {
            rp0Var.getClass();
        }
        return null;
    }

    public final ViewGroup y(tm0 tm0Var) {
        ViewGroup viewGroup = tm0Var.G;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (tm0Var.z > 0 && this.r.W0()) {
            View V0 = this.r.V0(tm0Var.z);
            if (V0 instanceof ViewGroup) {
                return (ViewGroup) V0;
            }
        }
        return null;
    }

    public final io0 z() {
        tm0 tm0Var = this.s;
        return tm0Var != null ? tm0Var.u.z() : this.u;
    }
}
