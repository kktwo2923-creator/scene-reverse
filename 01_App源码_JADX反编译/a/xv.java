package a;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class xv {

    /* renamed from: a, reason: collision with root package name */
    public final vb1 f727a;
    public View e;
    public int d = 0;
    public final wv b = new wv();
    public final ArrayList c = new ArrayList();

    public xv(vb1 vb1Var) {
        this.f727a = vb1Var;
    }

    public final void a(View view, int i, boolean z) {
        vb1 vb1Var = this.f727a;
        int childCount = i < 0 ? vb1Var.f641a.getChildCount() : f(i);
        this.b.e(childCount, z);
        if (z) {
            i(view);
        }
        RecyclerView recyclerView = vb1Var.f641a;
        recyclerView.addView(view, childCount);
        vc1 N = RecyclerView.N(view);
        wb1 wb1Var = recyclerView.o;
        if (wb1Var != null && N != null) {
            wb1Var.m(N);
        }
        ArrayList arrayList = recyclerView.E;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((aw0) recyclerView.E.get(size)).getClass();
            }
        }
    }

    public final void b(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        vb1 vb1Var = this.f727a;
        int childCount = i < 0 ? vb1Var.f641a.getChildCount() : f(i);
        this.b.e(childCount, z);
        if (z) {
            i(view);
        }
        vb1Var.getClass();
        vc1 N = RecyclerView.N(view);
        RecyclerView recyclerView = vb1Var.f641a;
        if (N != null) {
            if (!N.n() && !N.s()) {
                StringBuilder sb = new StringBuilder("Called attach on a child which is not detached: ");
                sb.append(N);
                throw new IllegalArgumentException(dl1.e(recyclerView, sb));
            }
            if (RecyclerView.E0) {
                Log.d("RecyclerView", "reAttach " + N);
            }
            N.j &= -257;
        } else if (RecyclerView.D0) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            sb2.append(", index: ");
            sb2.append(childCount);
            throw new IllegalArgumentException(dl1.e(recyclerView, sb2));
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public final void c(int i) {
        int f = f(i);
        this.b.f(f);
        RecyclerView recyclerView = this.f727a.f641a;
        View childAt = recyclerView.getChildAt(f);
        if (childAt != null) {
            vc1 N = RecyclerView.N(childAt);
            if (N != null) {
                if (N.n() && !N.s()) {
                    StringBuilder sb = new StringBuilder("called detach on an already detached child ");
                    sb.append(N);
                    throw new IllegalArgumentException(dl1.e(recyclerView, sb));
                }
                if (RecyclerView.E0) {
                    Log.d("RecyclerView", "tmpDetach " + N);
                }
                N.b(256);
            }
        } else if (RecyclerView.D0) {
            StringBuilder sb2 = new StringBuilder("No view at offset ");
            sb2.append(f);
            throw new IllegalArgumentException(dl1.e(recyclerView, sb2));
        }
        recyclerView.detachViewFromParent(f);
    }

    public final View d(int i) {
        return this.f727a.f641a.getChildAt(f(i));
    }

    public final int e() {
        return this.f727a.f641a.getChildCount() - this.c.size();
    }

    public final int f(int i) {
        if (i < 0) {
            return -1;
        }
        int childCount = this.f727a.f641a.getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            wv wvVar = this.b;
            int b = i - (i2 - wvVar.b(i2));
            if (b == 0) {
                while (wvVar.d(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += b;
        }
        return -1;
    }

    public final View g(int i) {
        return this.f727a.f641a.getChildAt(i);
    }

    public final int h() {
        return this.f727a.f641a.getChildCount();
    }

    public final void i(View view) {
        this.c.add(view);
        vb1 vb1Var = this.f727a;
        vb1Var.getClass();
        vc1 N = RecyclerView.N(view);
        if (N != null) {
            int i = N.q;
            View view2 = N.f642a;
            if (i != -1) {
                N.p = i;
            } else {
                WeakHashMap weakHashMap = qt1.f501a;
                N.p = ys1.c(view2);
            }
            RecyclerView recyclerView = vb1Var.f641a;
            if (recyclerView.Q()) {
                N.q = 4;
                recyclerView.x0.add(N);
            } else {
                WeakHashMap weakHashMap2 = qt1.f501a;
                ys1.s(view2, 4);
            }
        }
    }

    public final boolean j(View view) {
        return this.c.contains(view);
    }

    public final void k(int i) {
        vb1 vb1Var = this.f727a;
        int i2 = this.d;
        if (i2 == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i2 == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            int f = f(i);
            View childAt = vb1Var.f641a.getChildAt(f);
            if (childAt == null) {
                this.d = 0;
                this.e = null;
                return;
            }
            this.d = 1;
            this.e = childAt;
            if (this.b.f(f)) {
                l(childAt);
            }
            vb1Var.h(f);
            this.d = 0;
            this.e = null;
        } catch (Throwable th) {
            this.d = 0;
            this.e = null;
            throw th;
        }
    }

    public final void l(View view) {
        if (this.c.remove(view)) {
            vb1 vb1Var = this.f727a;
            vb1Var.getClass();
            vc1 N = RecyclerView.N(view);
            if (N != null) {
                int i = N.p;
                RecyclerView recyclerView = vb1Var.f641a;
                if (recyclerView.Q()) {
                    N.q = i;
                    recyclerView.x0.add(N);
                } else {
                    WeakHashMap weakHashMap = qt1.f501a;
                    ys1.s(N.f642a, i);
                }
                N.p = 0;
            }
        }
    }

    public final String toString() {
        return this.b.toString() + ", hidden list:" + this.c.size();
    }
}
