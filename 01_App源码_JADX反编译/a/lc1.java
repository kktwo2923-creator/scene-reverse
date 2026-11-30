package a;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class lc1 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f343a;
    public ArrayList b;
    public final ArrayList c;
    public final List d;
    public int e;
    public int f;
    public kc1 g;
    public final /* synthetic */ RecyclerView h;

    public lc1(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f343a = arrayList;
        this.b = null;
        this.c = new ArrayList();
        this.d = Collections.unmodifiableList(arrayList);
        this.e = 2;
        this.f = 2;
    }

    public final void a(vc1 vc1Var, boolean z) {
        RecyclerView.l(vc1Var);
        RecyclerView recyclerView = this.h;
        xc1 xc1Var = recyclerView.q0;
        View view = vc1Var.f642a;
        if (xc1Var != null) {
            wc1 wc1Var = xc1Var.e;
            qt1.o(view, wc1Var instanceof wc1 ? (w) wc1Var.e.remove(view) : null);
        }
        if (z) {
            ArrayList arrayList = recyclerView.q;
            if (arrayList.size() > 0) {
                dl1.t(arrayList.get(0));
                throw null;
            }
            if (recyclerView.j0 != null) {
                recyclerView.i.m(vc1Var);
            }
            if (RecyclerView.E0) {
                Log.d("RecyclerView", "dispatchViewRecycled: " + vc1Var);
            }
        }
        vc1Var.s = null;
        vc1Var.r = null;
        kc1 c = c();
        c.getClass();
        int i = vc1Var.f;
        ArrayList arrayList2 = c.a(i).f277a;
        if (((jc1) c.f309a.get(i)).b <= arrayList2.size()) {
            xk1.q(view);
        } else {
            if (RecyclerView.D0 && arrayList2.contains(vc1Var)) {
                throw new IllegalArgumentException("this scrap item already exists");
            }
            vc1Var.q();
            arrayList2.add(vc1Var);
        }
    }

    public final int b(int i) {
        RecyclerView recyclerView = this.h;
        if (i >= 0 && i < recyclerView.j0.b()) {
            return !recyclerView.j0.g ? i : recyclerView.g.f(i, 0);
        }
        throw new IndexOutOfBoundsException("invalid position " + i + ". State item count is " + recyclerView.j0.b() + recyclerView.C());
    }

    public final kc1 c() {
        if (this.g == null) {
            kc1 kc1Var = new kc1();
            kc1Var.f309a = new SparseArray();
            kc1Var.b = 0;
            kc1Var.c = Collections.newSetFromMap(new IdentityHashMap());
            this.g = kc1Var;
            d();
        }
        return this.g;
    }

    public final void d() {
        if (this.g != null) {
            RecyclerView recyclerView = this.h;
            if (recyclerView.o == null || !recyclerView.isAttachedToWindow()) {
                return;
            }
            kc1 kc1Var = this.g;
            kc1Var.c.add(recyclerView.o);
        }
    }

    public final void e(wb1 wb1Var, boolean z) {
        kc1 kc1Var = this.g;
        if (kc1Var == null) {
            return;
        }
        Set set = kc1Var.c;
        set.remove(wb1Var);
        if (set.size() != 0 || z) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = kc1Var.f309a;
            if (i >= sparseArray.size()) {
                return;
            }
            ArrayList arrayList = ((jc1) sparseArray.get(sparseArray.keyAt(i))).f277a;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                xk1.q(((vc1) arrayList.get(i2)).f642a);
            }
            i++;
        }
    }

    public final void f() {
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        if (RecyclerView.J0) {
            xs0 xs0Var = this.h.i0;
            int[] iArr = xs0Var.c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            xs0Var.d = 0;
        }
    }

    public final void g(int i) {
        if (RecyclerView.E0) {
            Log.d("RecyclerView", "Recycling cached view at index " + i);
        }
        ArrayList arrayList = this.c;
        vc1 vc1Var = (vc1) arrayList.get(i);
        if (RecyclerView.E0) {
            Log.d("RecyclerView", "CachedViewHolder to be recycled: " + vc1Var);
        }
        a(vc1Var, true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        vc1 N = RecyclerView.N(view);
        boolean n = N.n();
        RecyclerView recyclerView = this.h;
        if (n) {
            recyclerView.removeDetachedView(view, false);
        }
        if (N.m()) {
            N.n.l(N);
        } else if (N.t()) {
            N.j &= -33;
        }
        i(N);
        if (recyclerView.O == null || N.k()) {
            return;
        }
        recyclerView.O.d(N);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b3, code lost:
    
        r5 = r5 - 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(vc1 vc1Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean m = vc1Var.m();
        boolean z4 = true;
        RecyclerView recyclerView = this.h;
        View view = vc1Var.f642a;
        if (m || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(vc1Var.m());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.C());
            throw new IllegalArgumentException(sb.toString());
        }
        if (vc1Var.n()) {
            StringBuilder sb2 = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
            sb2.append(vc1Var);
            throw new IllegalArgumentException(dl1.e(recyclerView, sb2));
        }
        if (vc1Var.s()) {
            throw new IllegalArgumentException(dl1.e(recyclerView, new StringBuilder("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.")));
        }
        if ((vc1Var.j & 16) == 0) {
            WeakHashMap weakHashMap = qt1.f501a;
            if (ys1.i(view)) {
                z = true;
                wb1 wb1Var = recyclerView.o;
                z2 = RecyclerView.D0;
                ArrayList arrayList = this.c;
                if (!z2 && arrayList.contains(vc1Var)) {
                    StringBuilder sb3 = new StringBuilder("cached view received recycle internal? ");
                    sb3.append(vc1Var);
                    throw new IllegalArgumentException(dl1.e(recyclerView, sb3));
                }
                if (vc1Var.k()) {
                    if (RecyclerView.E0) {
                        Log.d("RecyclerView", "trying to recycle a non-recycleable holder. Hopefully, it will re-visit here. We are still removing it from animation lists" + recyclerView.C());
                    }
                    z4 = false;
                } else {
                    if (this.f <= 0 || vc1Var.g(526)) {
                        z3 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.f && size > 0) {
                            g(0);
                            size--;
                        }
                        if (RecyclerView.J0 && size > 0) {
                            xs0 xs0Var = recyclerView.i0;
                            int i = vc1Var.c;
                            if (xs0Var.c != null) {
                                int i2 = xs0Var.d * 2;
                                for (int i3 = 0; i3 < i2; i3 += 2) {
                                    if (xs0Var.c[i3] == i) {
                                        break;
                                    }
                                }
                            }
                            int i4 = size - 1;
                            loop1: while (i4 >= 0) {
                                int i5 = ((vc1) arrayList.get(i4)).c;
                                xs0 xs0Var2 = recyclerView.i0;
                                if (xs0Var2.c == null) {
                                    break;
                                }
                                int i6 = xs0Var2.d * 2;
                                for (int i7 = 0; i7 < i6; i7 += 2) {
                                    if (xs0Var2.c[i7] == i5) {
                                        break;
                                    }
                                }
                                break loop1;
                            }
                            size = i4 + 1;
                        }
                        arrayList.add(size, vc1Var);
                        z3 = true;
                    }
                    if (z3) {
                        z4 = false;
                    } else {
                        a(vc1Var, true);
                    }
                    r1 = z3;
                }
                recyclerView.i.m(vc1Var);
                if (r1 && !z4 && z) {
                    xk1.q(view);
                    vc1Var.s = null;
                    vc1Var.r = null;
                    return;
                }
                return;
            }
        }
        z = false;
        wb1 wb1Var2 = recyclerView.o;
        z2 = RecyclerView.D0;
        ArrayList arrayList2 = this.c;
        if (!z2) {
        }
        if (vc1Var.k()) {
        }
        recyclerView.i.m(vc1Var);
        if (r1) {
        }
    }

    public final void j(View view) {
        bc1 bc1Var;
        vc1 N = RecyclerView.N(view);
        boolean g = N.g(12);
        RecyclerView recyclerView = this.h;
        if (!g && N.o() && (bc1Var = recyclerView.O) != null) {
            g40 g40Var = (g40) bc1Var;
            if (N.f().isEmpty() && g40Var.g && !N.j()) {
                if (this.b == null) {
                    this.b = new ArrayList();
                }
                N.n = this;
                N.o = true;
                this.b.add(N);
                return;
            }
        }
        if (N.j() && !N.l() && !recyclerView.o.d) {
            throw new IllegalArgumentException(dl1.e(recyclerView, new StringBuilder("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
        }
        N.n = this;
        N.o = false;
        this.f343a.add(N);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x01e9, code lost:
    
        if (r3.g == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0219, code lost:
    
        if (r10.e != r6.d(r10.c)) goto L127;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x062d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vc1 k(int i, long j) {
        boolean z;
        vc1 vc1Var;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        ViewGroup.LayoutParams layoutParams;
        fc1 fc1Var;
        RecyclerView I;
        vc1 vc1Var2;
        int i2;
        vc1 vc1Var3;
        View view;
        int b;
        int size;
        int f;
        RecyclerView recyclerView = this.h;
        if (i < 0 || i >= recyclerView.j0.b()) {
            throw new IndexOutOfBoundsException("Invalid item position " + i + "(" + i + "). Item count:" + recyclerView.j0.b() + recyclerView.C());
        }
        rc1 rc1Var = recyclerView.j0;
        if (rc1Var.g) {
            ArrayList arrayList = this.b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        vc1Var = (vc1) this.b.get(i3);
                        if (!vc1Var.t() && vc1Var.e() == i) {
                            vc1Var.b(32);
                            break;
                        }
                        i3++;
                    } else if (recyclerView.o.d && (f = recyclerView.g.f(i, 0)) > 0 && f < recyclerView.o.c()) {
                        long d = recyclerView.o.d(f);
                        for (int i4 = 0; i4 < size; i4++) {
                            vc1 vc1Var4 = (vc1) this.b.get(i4);
                            if (!vc1Var4.t() && vc1Var4.e == d) {
                                vc1Var4.b(32);
                                vc1Var = vc1Var4;
                                break;
                            }
                        }
                    }
                }
                z = vc1Var == null;
            }
            vc1Var = null;
            if (vc1Var == null) {
            }
        } else {
            z = false;
            vc1Var = null;
        }
        ArrayList arrayList2 = this.c;
        ArrayList arrayList3 = this.f343a;
        if (vc1Var == null) {
            int size2 = arrayList3.size();
            for (int i5 = 0; i5 < size2; i5++) {
                vc1 vc1Var5 = (vc1) arrayList3.get(i5);
                if (!vc1Var5.t() && vc1Var5.e() == i && !vc1Var5.j() && (rc1Var.g || !vc1Var5.l())) {
                    vc1Var5.b(32);
                    vc1Var = vc1Var5;
                    break;
                }
            }
            xv xvVar = recyclerView.h;
            ArrayList arrayList4 = xvVar.c;
            int size3 = arrayList4.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size3) {
                    view = null;
                    break;
                }
                View view2 = (View) arrayList4.get(i6);
                xvVar.f727a.getClass();
                vc1 N = RecyclerView.N(view2);
                if (N.e() == i && !N.j() && !N.l()) {
                    view = view2;
                    break;
                }
                i6++;
            }
            if (view == null) {
                int size4 = arrayList2.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size4) {
                        vc1Var = null;
                        break;
                    }
                    vc1Var = (vc1) arrayList2.get(i7);
                    if (vc1Var.j() || vc1Var.e() != i || vc1Var.h()) {
                        i7++;
                    } else {
                        arrayList2.remove(i7);
                        if (RecyclerView.E0) {
                            Log.d("RecyclerView", "getScrapOrHiddenOrCachedHolderForPosition(" + i + ") found match in cache: " + vc1Var);
                        }
                    }
                }
            } else {
                vc1 N2 = RecyclerView.N(view);
                xv xvVar2 = recyclerView.h;
                int indexOfChild = xvVar2.f727a.f641a.indexOfChild(view);
                if (indexOfChild < 0) {
                    throw new IllegalArgumentException("view is not a child, cannot hide " + view);
                }
                wv wvVar = xvVar2.b;
                if (!wvVar.d(indexOfChild)) {
                    throw new RuntimeException("trying to unhide a view that was not hidden" + view);
                }
                wvVar.a(indexOfChild);
                xvVar2.l(view);
                xv xvVar3 = recyclerView.h;
                int indexOfChild2 = xvVar3.f727a.f641a.indexOfChild(view);
                if (indexOfChild2 != -1) {
                    wv wvVar2 = xvVar3.b;
                    if (!wvVar2.d(indexOfChild2)) {
                        b = indexOfChild2 - wvVar2.b(indexOfChild2);
                        if (b != -1) {
                            StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                            sb.append(N2);
                            throw new IllegalStateException(dl1.e(recyclerView, sb));
                        }
                        recyclerView.h.c(b);
                        j(view);
                        N2.b(8224);
                        vc1Var = N2;
                    }
                }
                b = -1;
                if (b != -1) {
                }
            }
            if (vc1Var != null) {
                if (!vc1Var.l()) {
                    int i8 = vc1Var.c;
                    if (i8 < 0 || i8 >= recyclerView.o.c()) {
                        StringBuilder sb2 = new StringBuilder("Inconsistency detected. Invalid view holder adapter position");
                        sb2.append(vc1Var);
                        throw new IndexOutOfBoundsException(dl1.e(recyclerView, sb2));
                    }
                    if (rc1Var.g || recyclerView.o.e(vc1Var.c) == vc1Var.f) {
                        wb1 wb1Var = recyclerView.o;
                        if (wb1Var.d) {
                        }
                        z = true;
                    }
                    vc1Var.b(4);
                    if (vc1Var.m()) {
                        recyclerView.removeDetachedView(vc1Var.f642a, false);
                        vc1Var.n.l(vc1Var);
                    } else if (vc1Var.t()) {
                        vc1Var.j &= -33;
                    }
                    i(vc1Var);
                    vc1Var = null;
                } else if (RecyclerView.D0 && !rc1Var.g) {
                    throw new IllegalStateException(dl1.e(recyclerView, new StringBuilder("should not receive a removed view unless it is pre layout")));
                }
            }
        }
        if (vc1Var == null) {
            int f2 = recyclerView.g.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.o.c()) {
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + f2 + ").state:" + rc1Var.b() + recyclerView.C());
            }
            int e = recyclerView.o.e(f2);
            wb1 wb1Var2 = recyclerView.o;
            if (wb1Var2.d) {
                long d2 = wb1Var2.d(f2);
                int size5 = arrayList3.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        vc1Var3 = (vc1) arrayList3.get(size5);
                        i2 = f2;
                        if (vc1Var3.e == d2 && !vc1Var3.t()) {
                            if (e == vc1Var3.f) {
                                vc1Var3.b(32);
                                if (vc1Var3.l() && !rc1Var.g) {
                                    vc1Var3.j = (vc1Var3.j & (-15)) | 2;
                                }
                            } else {
                                arrayList3.remove(size5);
                                View view3 = vc1Var3.f642a;
                                recyclerView.removeDetachedView(view3, false);
                                vc1 N3 = RecyclerView.N(view3);
                                N3.n = null;
                                N3.o = false;
                                N3.j &= -33;
                                i(N3);
                            }
                        }
                        size5--;
                        f2 = i2;
                    } else {
                        i2 = f2;
                        int size6 = arrayList2.size() - 1;
                        while (true) {
                            if (size6 < 0) {
                                break;
                            }
                            vc1 vc1Var6 = (vc1) arrayList2.get(size6);
                            if (vc1Var6.e != d2 || vc1Var6.h()) {
                                size6--;
                            } else if (e == vc1Var6.f) {
                                arrayList2.remove(size6);
                                vc1Var3 = vc1Var6;
                            } else {
                                g(size6);
                            }
                        }
                        vc1Var3 = null;
                    }
                }
                if (vc1Var3 != null) {
                    vc1Var3.c = i2;
                    z = true;
                }
                vc1Var = vc1Var3;
            }
            if (vc1Var == null) {
                if (RecyclerView.E0) {
                    Log.d("RecyclerView", "tryGetViewHolderForPositionByDeadline(" + i + ") fetching from shared pool");
                }
                jc1 jc1Var = (jc1) c().f309a.get(e);
                if (jc1Var != null) {
                    ArrayList arrayList5 = jc1Var.f277a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((vc1) arrayList5.get(size7)).h()) {
                                vc1Var2 = (vc1) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                vc1Var2 = null;
                if (vc1Var2 != null) {
                    vc1Var2.q();
                    boolean z7 = RecyclerView.D0;
                }
                vc1Var = vc1Var2;
            }
            if (vc1Var == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j2 = this.g.a(e).c;
                    if (j2 != 0 && j2 + nanoTime >= j) {
                        return null;
                    }
                }
                wb1 wb1Var3 = recyclerView.o;
                wb1Var3.getClass();
                try {
                    int i9 = mq1.f386a;
                    lq1.a("RV CreateView");
                    vc1Var = wb1Var3.k(recyclerView, e);
                    if (vc1Var.f642a.getParent() != null) {
                        throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                    }
                    vc1Var.f = e;
                    lq1.b();
                    if (RecyclerView.J0 && (I = RecyclerView.I(vc1Var.f642a)) != null) {
                        vc1Var.b = new WeakReference(I);
                    }
                    long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                    jc1 a2 = this.g.a(e);
                    long j3 = a2.c;
                    if (j3 != 0) {
                        nanoTime2 = (nanoTime2 / 4) + ((j3 / 4) * 3);
                    }
                    a2.c = nanoTime2;
                    if (RecyclerView.E0) {
                        Log.d("RecyclerView", "tryGetViewHolderForPositionByDeadline created new ViewHolder");
                    }
                } finally {
                    int i10 = mq1.f386a;
                    lq1.b();
                }
            }
        }
        if (z && !rc1Var.g && vc1Var.g(8192)) {
            vc1Var.j &= -8193;
            if (rc1Var.j) {
                bc1.b(vc1Var);
                bc1 bc1Var = recyclerView.O;
                vc1Var.f();
                bc1Var.getClass();
                ac1 ac1Var = new ac1();
                ac1Var.a(vc1Var);
                recyclerView.a0(vc1Var, ac1Var);
            }
        }
        boolean z8 = rc1Var.g;
        View view4 = vc1Var.f642a;
        if (z8 && vc1Var.i()) {
            vc1Var.g = i;
        } else if (!vc1Var.i() || (vc1Var.j & 2) != 0 || vc1Var.j()) {
            if (RecyclerView.D0 && vc1Var.l()) {
                StringBuilder sb3 = new StringBuilder("Removed holder should be bound and it should come here only in pre-layout. Holder: ");
                sb3.append(vc1Var);
                throw new IllegalStateException(dl1.e(recyclerView, sb3));
            }
            z2 = false;
            int f3 = recyclerView.g.f(i, 0);
            vc1Var.s = null;
            vc1Var.r = recyclerView;
            int i11 = vc1Var.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j4 = this.g.a(i11).d;
                if (j4 != 0 && j4 + nanoTime3 >= j) {
                    z4 = true;
                    z5 = false;
                    z6 = z5;
                    layoutParams = view4.getLayoutParams();
                    if (layoutParams == null) {
                        fc1Var = (fc1) recyclerView.generateDefaultLayoutParams();
                        view4.setLayoutParams(fc1Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        fc1Var = (fc1) layoutParams;
                    } else {
                        fc1Var = (fc1) recyclerView.generateLayoutParams(layoutParams);
                        view4.setLayoutParams(fc1Var);
                    }
                    fc1Var.c = vc1Var;
                    if (z || !z6) {
                        z4 = z2;
                    }
                    fc1Var.f = z4;
                    return vc1Var;
                }
            }
            if (vc1Var.n()) {
                recyclerView.attachViewToParent(view4, recyclerView.getChildCount(), view4.getLayoutParams());
                z3 = true;
            } else {
                z3 = false;
            }
            wb1 wb1Var4 = recyclerView.o;
            wb1Var4.getClass();
            boolean z9 = vc1Var.s == null;
            if (z9) {
                vc1Var.c = f3;
                if (wb1Var4.d) {
                    vc1Var.e = wb1Var4.d(f3);
                }
                vc1Var.j = (vc1Var.j & (-520)) | 1;
                int i12 = mq1.f386a;
                lq1.a("RV OnBindView");
            }
            vc1Var.s = wb1Var4;
            if (RecyclerView.D0) {
                if (view4.getParent() == null) {
                    WeakHashMap weakHashMap = qt1.f501a;
                    if (bt1.b(view4) != vc1Var.n()) {
                        throw new IllegalStateException("Temp-detached state out of sync with reality. holder.isTmpDetached(): " + vc1Var.n() + ", attached to window: " + bt1.b(view4) + ", holder: " + vc1Var);
                    }
                }
                if (view4.getParent() == null) {
                    WeakHashMap weakHashMap2 = qt1.f501a;
                    if (bt1.b(view4)) {
                        throw new IllegalStateException("Attempting to bind attached holder with no parent (AKA temp detached): " + vc1Var);
                    }
                }
            }
            wb1Var4.j(vc1Var, f3, vc1Var.f());
            if (z9) {
                ArrayList arrayList6 = vc1Var.k;
                if (arrayList6 != null) {
                    arrayList6.clear();
                }
                vc1Var.j &= -1025;
                ViewGroup.LayoutParams layoutParams2 = view4.getLayoutParams();
                if (layoutParams2 instanceof fc1) {
                    ((fc1) layoutParams2).e = true;
                }
            }
            if (z3) {
                recyclerView.detachViewFromParent(view4);
            }
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            jc1 a3 = this.g.a(vc1Var.f);
            long j5 = a3.d;
            if (j5 != 0) {
                nanoTime4 = (nanoTime4 / 4) + ((j5 / 4) * 3);
            }
            a3.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.D;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                z4 = true;
            } else {
                WeakHashMap weakHashMap3 = qt1.f501a;
                if (ys1.c(view4) == 0) {
                    z4 = true;
                    ys1.s(view4, 1);
                } else {
                    z4 = true;
                }
                xc1 xc1Var = recyclerView.q0;
                if (xc1Var != null) {
                    wc1 wc1Var = xc1Var.e;
                    if (wc1Var instanceof wc1) {
                        wc1Var.getClass();
                        View.AccessibilityDelegate d3 = qt1.d(view4);
                        w wVar = d3 == null ? null : d3 instanceof u ? ((u) d3).f602a : new w(d3);
                        if (wVar != null && wVar != wc1Var) {
                            wc1Var.e.put(view4, wVar);
                        }
                    }
                    qt1.o(view4, wc1Var);
                }
            }
            if (rc1Var.g) {
                vc1Var.g = i;
            }
            z5 = z4;
            z6 = z5;
            layoutParams = view4.getLayoutParams();
            if (layoutParams == null) {
            }
            fc1Var.c = vc1Var;
            if (z) {
            }
            z4 = z2;
            fc1Var.f = z4;
            return vc1Var;
        }
        z4 = true;
        z2 = false;
        z6 = false;
        layoutParams = view4.getLayoutParams();
        if (layoutParams == null) {
        }
        fc1Var.c = vc1Var;
        if (z) {
        }
        z4 = z2;
        fc1Var.f = z4;
        return vc1Var;
    }

    public final void l(vc1 vc1Var) {
        if (vc1Var.o) {
            this.b.remove(vc1Var);
        } else {
            this.f343a.remove(vc1Var);
        }
        vc1Var.n = null;
        vc1Var.o = false;
        vc1Var.j &= -33;
    }

    public final void m() {
        androidx.recyclerview.widget.a aVar = this.h.p;
        this.f = this.e + (aVar != null ? aVar.l : 0);
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f; size--) {
            g(size);
        }
    }
}
