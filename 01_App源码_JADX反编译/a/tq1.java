package a;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class tq1 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public rq1 c;
    public ViewGroup d;

    /* JADX WARN: Removed duplicated region for block: B:11:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ec A[EDGE_INSN: B:120:0x01ec->B:121:0x01ec BREAK  A[LOOP:1: B:17:0x0088->B:29:0x01e2], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008d  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onPreDraw() {
        ArrayList arrayList;
        rq1 rq1Var;
        int i;
        nq nqVar;
        nq nqVar2;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        pq1 pq1Var;
        View view;
        rq1 rq1Var2;
        yq1 yq1Var;
        View view2;
        View view3;
        rq1 rq1Var3;
        ViewGroup viewGroup = this.d;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        ArrayList arrayList2 = uq1.c;
        ViewGroup viewGroup2 = this.d;
        int i6 = 1;
        if (!arrayList2.remove(viewGroup2)) {
            return true;
        }
        nq b = uq1.b();
        Long l = null;
        ArrayList arrayList3 = (ArrayList) b.getOrDefault(viewGroup2, null);
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            b.put(viewGroup2, arrayList3);
        } else if (arrayList3.size() > 0) {
            arrayList = new ArrayList(arrayList3);
            rq1Var = this.c;
            arrayList3.add(rq1Var);
            rq1Var.a(new gf0(this, 1, b));
            i = 0;
            rq1Var.h(viewGroup2, false);
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((rq1) it.next()).x(viewGroup2);
                }
            }
            rq1Var.m = new ArrayList();
            rq1Var.n = new ArrayList();
            hm1 hm1Var = rq1Var.i;
            hm1 hm1Var2 = rq1Var.j;
            nqVar = new nq((nq) hm1Var.c);
            nqVar2 = new nq((nq) hm1Var2.c);
            i2 = 0;
            while (true) {
                iArr = rq1Var.l;
                if (i2 < iArr.length) {
                    break;
                }
                int i7 = iArr[i2];
                if (i7 == i6) {
                    rq1Var2 = rq1Var;
                    for (int i8 = nqVar.e - 1; i8 >= 0; i8--) {
                        View view4 = (View) nqVar.h(i8);
                        if (view4 != null && rq1Var2.s(view4) && (yq1Var = (yq1) nqVar2.remove(view4)) != null && rq1Var2.s(yq1Var.b)) {
                            rq1Var2.m.add((yq1) nqVar.i(i8));
                            rq1Var2.n.add(yq1Var);
                        }
                    }
                } else if (i7 == 2) {
                    rq1Var2 = rq1Var;
                    nq nqVar3 = (nq) hm1Var.f;
                    nq nqVar4 = (nq) hm1Var2.f;
                    int i9 = nqVar3.e;
                    for (int i10 = 0; i10 < i9; i10++) {
                        View view5 = (View) nqVar3.j(i10);
                        if (view5 != null && rq1Var2.s(view5) && (view2 = (View) nqVar4.getOrDefault(nqVar3.h(i10), null)) != null && rq1Var2.s(view2)) {
                            yq1 yq1Var2 = (yq1) nqVar.getOrDefault(view5, null);
                            yq1 yq1Var3 = (yq1) nqVar2.getOrDefault(view2, null);
                            if (yq1Var2 != null && yq1Var3 != null) {
                                rq1Var2.m.add(yq1Var2);
                                rq1Var2.n.add(yq1Var3);
                                nqVar.remove(view5);
                                nqVar2.remove(view2);
                            }
                        }
                    }
                } else if (i7 != 3) {
                    if (i7 == 4) {
                        r01 r01Var = (r01) hm1Var.e;
                        r01 r01Var2 = (r01) hm1Var2.e;
                        int f = r01Var.f();
                        int i11 = i;
                        while (i11 < f) {
                            View view6 = (View) r01Var.g(i11);
                            if (view6 == null || !rq1Var.s(view6)) {
                                rq1Var3 = rq1Var;
                            } else {
                                if (r01Var.c) {
                                    r01Var.c();
                                }
                                View view7 = (View) r01Var2.d(r01Var.d[i11], l);
                                rq1Var3 = rq1Var;
                                if (view7 != null && rq1Var3.s(view7)) {
                                    yq1 yq1Var4 = (yq1) nqVar.getOrDefault(view6, l);
                                    yq1 yq1Var5 = (yq1) nqVar2.getOrDefault(view7, l);
                                    if (yq1Var4 != null && yq1Var5 != null) {
                                        rq1Var3.m.add(yq1Var4);
                                        rq1Var3.n.add(yq1Var5);
                                        nqVar.remove(view6);
                                        nqVar2.remove(view7);
                                    }
                                }
                            }
                            i11++;
                            rq1Var = rq1Var3;
                            l = null;
                        }
                    }
                    rq1Var2 = rq1Var;
                } else {
                    rq1Var2 = rq1Var;
                    SparseArray sparseArray = (SparseArray) hm1Var.d;
                    SparseArray sparseArray2 = (SparseArray) hm1Var2.d;
                    int size = sparseArray.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        View view8 = (View) sparseArray.valueAt(i12);
                        if (view8 != null && rq1Var2.s(view8) && (view3 = (View) sparseArray2.get(sparseArray.keyAt(i12))) != null && rq1Var2.s(view3)) {
                            yq1 yq1Var6 = (yq1) nqVar.getOrDefault(view8, null);
                            yq1 yq1Var7 = (yq1) nqVar2.getOrDefault(view3, null);
                            if (yq1Var6 != null && yq1Var7 != null) {
                                rq1Var2.m.add(yq1Var6);
                                rq1Var2.n.add(yq1Var7);
                                nqVar.remove(view8);
                                nqVar2.remove(view3);
                            }
                        }
                    }
                }
                i2++;
                rq1Var = rq1Var2;
                i = 0;
                l = null;
                i6 = 1;
            }
            rq1 rq1Var4 = rq1Var;
            for (i3 = 0; i3 < nqVar.e; i3++) {
                yq1 yq1Var8 = (yq1) nqVar.j(i3);
                if (rq1Var4.s(yq1Var8.b)) {
                    rq1Var4.m.add(yq1Var8);
                    rq1Var4.n.add(null);
                }
            }
            for (i4 = 0; i4 < nqVar2.e; i4++) {
                yq1 yq1Var9 = (yq1) nqVar2.j(i4);
                if (rq1Var4.s(yq1Var9.b)) {
                    rq1Var4.n.add(yq1Var9);
                    rq1Var4.m.add(null);
                }
            }
            nq o = rq1.o();
            int i13 = o.e;
            lv1 lv1Var = gv1.f198a;
            WindowId windowId = viewGroup2.getWindowId();
            for (i5 = i13 - 1; i5 >= 0; i5--) {
                Animator animator = (Animator) o.h(i5);
                if (animator != null && (pq1Var = (pq1) o.getOrDefault(animator, null)) != null && (view = pq1Var.f470a) != null) {
                    ow1 ow1Var = pq1Var.d;
                    if ((ow1Var instanceof nw1) && ((nw1) ow1Var).f424a.equals(windowId)) {
                        yq1 q = rq1Var4.q(view, true);
                        yq1 n = rq1Var4.n(view, true);
                        if (q == null && n == null) {
                            n = (yq1) ((nq) rq1Var4.j.c).getOrDefault(view, null);
                        }
                        if ((q != null || n != null) && pq1Var.e.r(pq1Var.c, n)) {
                            if (animator.isRunning() || animator.isStarted()) {
                                animator.cancel();
                            } else {
                                o.remove(animator);
                            }
                        }
                    }
                }
            }
            rq1Var4.l(viewGroup2, rq1Var4.i, rq1Var4.j, rq1Var4.m, rq1Var4.n);
            rq1Var4.y();
            return true;
        }
        arrayList = null;
        rq1Var = this.c;
        arrayList3.add(rq1Var);
        rq1Var.a(new gf0(this, 1, b));
        i = 0;
        rq1Var.h(viewGroup2, false);
        if (arrayList != null) {
        }
        rq1Var.m = new ArrayList();
        rq1Var.n = new ArrayList();
        hm1 hm1Var3 = rq1Var.i;
        hm1 hm1Var22 = rq1Var.j;
        nqVar = new nq((nq) hm1Var3.c);
        nqVar2 = new nq((nq) hm1Var22.c);
        i2 = 0;
        while (true) {
            iArr = rq1Var.l;
            if (i2 < iArr.length) {
            }
            i2++;
            rq1Var = rq1Var2;
            i = 0;
            l = null;
            i6 = 1;
        }
        rq1 rq1Var42 = rq1Var;
        while (i3 < nqVar.e) {
        }
        while (i4 < nqVar2.e) {
        }
        nq o2 = rq1.o();
        int i132 = o2.e;
        lv1 lv1Var2 = gv1.f198a;
        WindowId windowId2 = viewGroup2.getWindowId();
        while (i5 >= 0) {
        }
        rq1Var42.l(viewGroup2, rq1Var42.i, rq1Var42.j, rq1Var42.m, rq1Var42.n);
        rq1Var42.y();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewGroup viewGroup = this.d;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        ArrayList arrayList = uq1.c;
        ViewGroup viewGroup2 = this.d;
        arrayList.remove(viewGroup2);
        ArrayList arrayList2 = (ArrayList) uq1.b().getOrDefault(viewGroup2, null);
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((rq1) it.next()).x(viewGroup2);
            }
        }
        this.c.i(true);
    }
}
