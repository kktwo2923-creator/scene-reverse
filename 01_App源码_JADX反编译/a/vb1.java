package a;

import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class vb1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f641a;

    public /* synthetic */ vb1(RecyclerView recyclerView) {
        this.f641a = recyclerView;
    }

    public final void a(xj xjVar) {
        int i = xjVar.f714a;
        RecyclerView recyclerView = this.f641a;
        if (i == 1) {
            recyclerView.p.h0(xjVar.b, xjVar.d);
            return;
        }
        if (i == 2) {
            recyclerView.p.k0(xjVar.b, xjVar.d);
        } else if (i == 4) {
            recyclerView.p.m0(recyclerView, xjVar.b, xjVar.d);
        } else {
            if (i != 8) {
                return;
            }
            recyclerView.p.j0(xjVar.b, xjVar.d);
        }
    }

    public final vc1 b(int i) {
        RecyclerView recyclerView = this.f641a;
        int h = recyclerView.h.h();
        int i2 = 0;
        vc1 vc1Var = null;
        while (true) {
            if (i2 >= h) {
                break;
            }
            vc1 N = RecyclerView.N(recyclerView.h.g(i2));
            if (N != null && !N.l() && N.c == i) {
                if (!recyclerView.h.j(N.f642a)) {
                    vc1Var = N;
                    break;
                }
                vc1Var = N;
            }
            i2++;
        }
        if (vc1Var == null) {
            return null;
        }
        if (!recyclerView.h.j(vc1Var.f642a)) {
            return vc1Var;
        }
        if (RecyclerView.E0) {
            Log.d("RecyclerView", "assuming view holder cannot be find because it is hidden");
        }
        return null;
    }

    public final void c(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = this.f641a;
        int h = recyclerView.h.h();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < h; i6++) {
            View g = recyclerView.h.g(i6);
            vc1 N = RecyclerView.N(g);
            if (N != null && !N.s() && (i4 = N.c) >= i && i4 < i5) {
                N.b(2);
                N.a(obj);
                ((fc1) g.getLayoutParams()).e = true;
            }
        }
        lc1 lc1Var = recyclerView.e;
        ArrayList arrayList = lc1Var.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            vc1 vc1Var = (vc1) arrayList.get(size);
            if (vc1Var != null && (i3 = vc1Var.c) >= i && i3 < i5) {
                vc1Var.b(2);
                lc1Var.g(size);
            }
        }
        recyclerView.n0 = true;
    }

    public final void d(int i, int i2) {
        RecyclerView recyclerView = this.f641a;
        int h = recyclerView.h.h();
        for (int i3 = 0; i3 < h; i3++) {
            vc1 N = RecyclerView.N(recyclerView.h.g(i3));
            if (N != null && !N.s() && N.c >= i) {
                if (RecyclerView.E0) {
                    Log.d("RecyclerView", "offsetPositionRecordsForInsert attached child " + i3 + " holder " + N + " now at position " + (N.c + i2));
                }
                N.p(i2, false);
                recyclerView.j0.f = true;
            }
        }
        ArrayList arrayList = recyclerView.e.c;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            vc1 vc1Var = (vc1) arrayList.get(i4);
            if (vc1Var != null && vc1Var.c >= i) {
                if (RecyclerView.E0) {
                    Log.d("RecyclerView", "offsetPositionRecordsForInsert cached " + i4 + " holder " + vc1Var + " now at position " + (vc1Var.c + i2));
                }
                vc1Var.p(i2, false);
            }
        }
        recyclerView.requestLayout();
        recyclerView.m0 = true;
    }

    public final void e(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        RecyclerView recyclerView = this.f641a;
        int h = recyclerView.h.h();
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        boolean z = false;
        for (int i11 = 0; i11 < h; i11++) {
            vc1 N = RecyclerView.N(recyclerView.h.g(i11));
            if (N != null && (i10 = N.c) >= i4 && i10 <= i3) {
                if (RecyclerView.E0) {
                    Log.d("RecyclerView", "offsetPositionRecordsForMove attached child " + i11 + " holder " + N);
                }
                if (N.c == i) {
                    N.p(i2 - i, false);
                } else {
                    N.p(i5, false);
                }
                recyclerView.j0.f = true;
            }
        }
        lc1 lc1Var = recyclerView.e;
        lc1Var.getClass();
        if (i < i2) {
            i7 = i;
            i6 = i2;
            i8 = -1;
        } else {
            i6 = i;
            i7 = i2;
            i8 = 1;
        }
        ArrayList arrayList = lc1Var.c;
        int size = arrayList.size();
        int i12 = 0;
        while (i12 < size) {
            vc1 vc1Var = (vc1) arrayList.get(i12);
            if (vc1Var != null && (i9 = vc1Var.c) >= i7 && i9 <= i6) {
                if (i9 == i) {
                    vc1Var.p(i2 - i, z);
                } else {
                    vc1Var.p(i8, z);
                }
                if (RecyclerView.E0) {
                    Log.d("RecyclerView", "offsetPositionRecordsForMove cached child " + i12 + " holder " + vc1Var);
                }
            }
            i12++;
            z = false;
        }
        recyclerView.requestLayout();
        recyclerView.m0 = true;
    }

    public final void f(vc1 vc1Var, ac1 ac1Var, ac1 ac1Var2) {
        RecyclerView recyclerView = this.f641a;
        recyclerView.getClass();
        vc1Var.r(false);
        g40 g40Var = (g40) recyclerView.O;
        if (ac1Var != null) {
            g40Var.getClass();
            int i = ac1Var.f20a;
            int i2 = ac1Var2.f20a;
            if (i != i2 || ac1Var.b != ac1Var2.b) {
                if (!g40Var.g(vc1Var, i, ac1Var.b, i2, ac1Var2.b)) {
                    return;
                }
                recyclerView.X();
            }
        }
        g40Var.l(vc1Var);
        vc1Var.f642a.setAlpha(0.0f);
        g40Var.i.add(vc1Var);
        recyclerView.X();
    }

    public final void g(vc1 vc1Var, ac1 ac1Var, ac1 ac1Var2) {
        RecyclerView recyclerView = this.f641a;
        recyclerView.e.l(vc1Var);
        recyclerView.h(vc1Var);
        vc1Var.r(false);
        g40 g40Var = (g40) recyclerView.O;
        g40Var.getClass();
        int i = ac1Var.f20a;
        int i2 = ac1Var.b;
        View view = vc1Var.f642a;
        int left = ac1Var2 == null ? view.getLeft() : ac1Var2.f20a;
        int top = ac1Var2 == null ? view.getTop() : ac1Var2.b;
        if (vc1Var.l() || (i == left && i2 == top)) {
            g40Var.l(vc1Var);
            g40Var.h.add(vc1Var);
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            if (!g40Var.g(vc1Var, i, i2, left, top)) {
                return;
            }
        }
        recyclerView.X();
    }

    public final void h(int i) {
        RecyclerView recyclerView = this.f641a;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.r(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }
}
