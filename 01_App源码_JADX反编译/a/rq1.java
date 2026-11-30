package a;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class rq1 implements Cloneable {
    public static final int[] w = {2, 1, 3, 4};
    public static final fc0 x = new fc0(29);
    public static final ThreadLocal y = new ThreadLocal();
    public ArrayList m;
    public ArrayList n;
    public xk1 u;
    public final String c = getClass().getName();
    public long d = -1;
    public long e = -1;
    public TimeInterpolator f = null;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public hm1 i = new hm1(5);
    public hm1 j = new hm1(5);
    public wq1 k = null;
    public final int[] l = w;
    public final ArrayList o = new ArrayList();
    public int p = 0;
    public boolean q = false;
    public boolean r = false;
    public ArrayList s = null;
    public ArrayList t = new ArrayList();
    public fc0 v = x;

    public static void c(hm1 hm1Var, View view, yq1 yq1Var) {
        ((nq) hm1Var.c).put(view, yq1Var);
        int id = view.getId();
        if (id >= 0) {
            if (((SparseArray) hm1Var.d).indexOfKey(id) >= 0) {
                ((SparseArray) hm1Var.d).put(id, null);
            } else {
                ((SparseArray) hm1Var.d).put(id, view);
            }
        }
        WeakHashMap weakHashMap = qt1.f501a;
        String k = et1.k(view);
        if (k != null) {
            if (((nq) hm1Var.f).containsKey(k)) {
                ((nq) hm1Var.f).put(k, null);
            } else {
                ((nq) hm1Var.f).put(k, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                r01 r01Var = (r01) hm1Var.e;
                if (r01Var.c) {
                    r01Var.c();
                }
                if (xk1.m(r01Var.d, r01Var.f, itemIdAtPosition) < 0) {
                    ys1.r(view, true);
                    ((r01) hm1Var.e).e(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) ((r01) hm1Var.e).d(itemIdAtPosition, null);
                if (view2 != null) {
                    ys1.r(view2, false);
                    ((r01) hm1Var.e).e(itemIdAtPosition, null);
                }
            }
        }
    }

    public static nq o() {
        ThreadLocal threadLocal = y;
        nq nqVar = (nq) threadLocal.get();
        if (nqVar != null) {
            return nqVar;
        }
        nq nqVar2 = new nq();
        threadLocal.set(nqVar2);
        return nqVar2;
    }

    public static boolean t(yq1 yq1Var, yq1 yq1Var2, String str) {
        Object obj = yq1Var.f748a.get(str);
        Object obj2 = yq1Var2.f748a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A(xk1 xk1Var) {
        this.u = xk1Var;
    }

    public void B(TimeInterpolator timeInterpolator) {
        this.f = timeInterpolator;
    }

    public void C(fc0 fc0Var) {
        if (fc0Var == null) {
            this.v = x;
        } else {
            this.v = fc0Var;
        }
    }

    public void D() {
    }

    public void E(long j) {
        this.d = j;
    }

    public final void F() {
        if (this.p == 0) {
            ArrayList arrayList = this.s;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.s.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((qq1) arrayList2.get(i)).b();
                }
            }
            this.r = false;
        }
        this.p++;
    }

    public String G(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.e != -1) {
            str2 = str2 + "dur(" + this.e + ") ";
        }
        if (this.d != -1) {
            str2 = str2 + "dly(" + this.d + ") ";
        }
        if (this.f != null) {
            str2 = str2 + "interp(" + this.f + ") ";
        }
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        ArrayList arrayList2 = this.h;
        if (size <= 0 && arrayList2.size() <= 0) {
            return str2;
        }
        String e = wk1.e(str2, "tgts(");
        if (arrayList.size() > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (i > 0) {
                    e = wk1.e(e, ", ");
                }
                e = e + arrayList.get(i);
            }
        }
        if (arrayList2.size() > 0) {
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                if (i2 > 0) {
                    e = wk1.e(e, ", ");
                }
                e = e + arrayList2.get(i2);
            }
        }
        return wk1.e(e, ")");
    }

    public void a(qq1 qq1Var) {
        if (this.s == null) {
            this.s = new ArrayList();
        }
        this.s.add(qq1Var);
    }

    public void b(View view) {
        this.h.add(view);
    }

    public abstract void d(yq1 yq1Var);

    public final void e(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            yq1 yq1Var = new yq1(view);
            if (z) {
                g(yq1Var);
            } else {
                d(yq1Var);
            }
            yq1Var.c.add(this);
            f(yq1Var);
            if (z) {
                c(this.i, view, yq1Var);
            } else {
                c(this.j, view, yq1Var);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                e(viewGroup.getChildAt(i), z);
            }
        }
    }

    public void f(yq1 yq1Var) {
    }

    public abstract void g(yq1 yq1Var);

    public final void h(ViewGroup viewGroup, boolean z) {
        i(z);
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        ArrayList arrayList2 = this.h;
        if (size <= 0 && arrayList2.size() <= 0) {
            e(viewGroup, z);
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            View findViewById = viewGroup.findViewById(((Integer) arrayList.get(i)).intValue());
            if (findViewById != null) {
                yq1 yq1Var = new yq1(findViewById);
                if (z) {
                    g(yq1Var);
                } else {
                    d(yq1Var);
                }
                yq1Var.c.add(this);
                f(yq1Var);
                if (z) {
                    c(this.i, findViewById, yq1Var);
                } else {
                    c(this.j, findViewById, yq1Var);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            View view = (View) arrayList2.get(i2);
            yq1 yq1Var2 = new yq1(view);
            if (z) {
                g(yq1Var2);
            } else {
                d(yq1Var2);
            }
            yq1Var2.c.add(this);
            f(yq1Var2);
            if (z) {
                c(this.i, view, yq1Var2);
            } else {
                c(this.j, view, yq1Var2);
            }
        }
    }

    public final void i(boolean z) {
        if (z) {
            ((nq) this.i.c).clear();
            ((SparseArray) this.i.d).clear();
            ((r01) this.i.e).a();
        } else {
            ((nq) this.j.c).clear();
            ((SparseArray) this.j.d).clear();
            ((r01) this.j.e).a();
        }
    }

    @Override // 
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public rq1 clone() {
        try {
            rq1 rq1Var = (rq1) super.clone();
            rq1Var.t = new ArrayList();
            rq1Var.i = new hm1(5);
            rq1Var.j = new hm1(5);
            rq1Var.m = null;
            rq1Var.n = null;
            return rq1Var;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator k(ViewGroup viewGroup, yq1 yq1Var, yq1 yq1Var2) {
        return null;
    }

    public void l(ViewGroup viewGroup, hm1 hm1Var, hm1 hm1Var2, ArrayList arrayList, ArrayList arrayList2) {
        Animator k;
        int i;
        View view;
        yq1 yq1Var;
        Animator animator;
        nq o = o();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            yq1 yq1Var2 = (yq1) arrayList.get(i2);
            yq1 yq1Var3 = (yq1) arrayList2.get(i2);
            yq1 yq1Var4 = null;
            if (yq1Var2 != null && !yq1Var2.c.contains(this)) {
                yq1Var2 = null;
            }
            if (yq1Var3 != null && !yq1Var3.c.contains(this)) {
                yq1Var3 = null;
            }
            if (!(yq1Var2 == null && yq1Var3 == null) && ((yq1Var2 == null || yq1Var3 == null || r(yq1Var2, yq1Var3)) && (k = k(viewGroup, yq1Var2, yq1Var3)) != null)) {
                String str = this.c;
                if (yq1Var3 != null) {
                    String[] p = p();
                    view = yq1Var3.b;
                    if (p != null && p.length > 0) {
                        yq1Var = new yq1(view);
                        yq1 yq1Var5 = (yq1) ((nq) hm1Var2.c).getOrDefault(view, null);
                        i = size;
                        if (yq1Var5 != null) {
                            int i3 = 0;
                            while (i3 < p.length) {
                                HashMap hashMap = yq1Var.f748a;
                                String str2 = p[i3];
                                hashMap.put(str2, yq1Var5.f748a.get(str2));
                                i3++;
                                p = p;
                            }
                        }
                        int i4 = o.e;
                        for (int i5 = 0; i5 < i4; i5++) {
                            animator = null;
                            pq1 pq1Var = (pq1) o.getOrDefault((Animator) o.h(i5), null);
                            if (pq1Var.c != null && pq1Var.f470a == view && pq1Var.b.equals(str) && pq1Var.c.equals(yq1Var)) {
                                break;
                            }
                        }
                    } else {
                        i = size;
                        yq1Var = null;
                    }
                    animator = k;
                    k = animator;
                    yq1Var4 = yq1Var;
                } else {
                    i = size;
                    view = yq1Var2.b;
                }
                if (k != null) {
                    lv1 lv1Var = gv1.f198a;
                    nw1 nw1Var = new nw1(viewGroup);
                    pq1 pq1Var2 = new pq1();
                    pq1Var2.f470a = view;
                    pq1Var2.b = str;
                    pq1Var2.c = yq1Var4;
                    pq1Var2.d = nw1Var;
                    pq1Var2.e = this;
                    o.put(k, pq1Var2);
                    this.t.add(k);
                }
            } else {
                i = size;
            }
            i2++;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i6 = 0; i6 < sparseIntArray.size(); i6++) {
                Animator animator2 = (Animator) this.t.get(sparseIntArray.keyAt(i6));
                animator2.setStartDelay(animator2.getStartDelay() + (sparseIntArray.valueAt(i6) - Long.MAX_VALUE));
            }
        }
    }

    public final void m() {
        int i = this.p - 1;
        this.p = i;
        if (i == 0) {
            ArrayList arrayList = this.s;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.s.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((qq1) arrayList2.get(i2)).d(this);
                }
            }
            for (int i3 = 0; i3 < ((r01) this.i.e).f(); i3++) {
                View view = (View) ((r01) this.i.e).g(i3);
                if (view != null) {
                    WeakHashMap weakHashMap = qt1.f501a;
                    ys1.r(view, false);
                }
            }
            for (int i4 = 0; i4 < ((r01) this.j.e).f(); i4++) {
                View view2 = (View) ((r01) this.j.e).g(i4);
                if (view2 != null) {
                    WeakHashMap weakHashMap2 = qt1.f501a;
                    ys1.r(view2, false);
                }
            }
            this.r = true;
        }
    }

    public final yq1 n(View view, boolean z) {
        wq1 wq1Var = this.k;
        if (wq1Var != null) {
            return wq1Var.n(view, z);
        }
        ArrayList arrayList = z ? this.m : this.n;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            yq1 yq1Var = (yq1) arrayList.get(i);
            if (yq1Var == null) {
                return null;
            }
            if (yq1Var.b == view) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return (yq1) (z ? this.n : this.m).get(i);
        }
        return null;
    }

    public String[] p() {
        return null;
    }

    public final yq1 q(View view, boolean z) {
        wq1 wq1Var = this.k;
        if (wq1Var != null) {
            return wq1Var.q(view, z);
        }
        return (yq1) ((nq) (z ? this.i : this.j).c).getOrDefault(view, null);
    }

    public boolean r(yq1 yq1Var, yq1 yq1Var2) {
        if (yq1Var == null || yq1Var2 == null) {
            return false;
        }
        String[] p = p();
        if (p == null) {
            Iterator it = yq1Var.f748a.keySet().iterator();
            while (it.hasNext()) {
                if (t(yq1Var, yq1Var2, (String) it.next())) {
                }
            }
            return false;
        }
        for (String str : p) {
            if (!t(yq1Var, yq1Var2, str)) {
            }
        }
        return false;
        return true;
    }

    public final boolean s(View view) {
        int id = view.getId();
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        ArrayList arrayList2 = this.h;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    public final String toString() {
        return G("");
    }

    public void u(View view) {
        if (this.r) {
            return;
        }
        nq o = o();
        int i = o.e;
        lv1 lv1Var = gv1.f198a;
        WindowId windowId = view.getWindowId();
        for (int i2 = i - 1; i2 >= 0; i2--) {
            pq1 pq1Var = (pq1) o.j(i2);
            if (pq1Var.f470a != null) {
                ow1 ow1Var = pq1Var.d;
                if ((ow1Var instanceof nw1) && ((nw1) ow1Var).f424a.equals(windowId)) {
                    ((Animator) o.h(i2)).pause();
                }
            }
        }
        ArrayList arrayList = this.s;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.s.clone();
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((qq1) arrayList2.get(i3)).c();
            }
        }
        this.q = true;
    }

    public void v(qq1 qq1Var) {
        ArrayList arrayList = this.s;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(qq1Var);
        if (this.s.size() == 0) {
            this.s = null;
        }
    }

    public void w(View view) {
        this.h.remove(view);
    }

    public void x(ViewGroup viewGroup) {
        if (this.q) {
            if (!this.r) {
                nq o = o();
                int i = o.e;
                lv1 lv1Var = gv1.f198a;
                WindowId windowId = viewGroup.getWindowId();
                for (int i2 = i - 1; i2 >= 0; i2--) {
                    pq1 pq1Var = (pq1) o.j(i2);
                    if (pq1Var.f470a != null) {
                        ow1 ow1Var = pq1Var.d;
                        if ((ow1Var instanceof nw1) && ((nw1) ow1Var).f424a.equals(windowId)) {
                            ((Animator) o.h(i2)).resume();
                        }
                    }
                }
                ArrayList arrayList = this.s;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.s.clone();
                    int size = arrayList2.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((qq1) arrayList2.get(i3)).e();
                    }
                }
            }
            this.q = false;
        }
    }

    public void y() {
        F();
        nq o = o();
        Iterator it = this.t.iterator();
        while (it.hasNext()) {
            Animator animator = (Animator) it.next();
            if (o.containsKey(animator)) {
                F();
                if (animator != null) {
                    animator.addListener(new oq1(this, o));
                    long j = this.e;
                    if (j >= 0) {
                        animator.setDuration(j);
                    }
                    long j2 = this.d;
                    if (j2 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j2);
                    }
                    TimeInterpolator timeInterpolator = this.f;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new j1(1, this));
                    animator.start();
                }
            }
        }
        this.t.clear();
        m();
    }

    public void z(long j) {
        this.e = j;
    }
}
