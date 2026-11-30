package a;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class zs0 implements Runnable {
    public static final ThreadLocal g = new ThreadLocal();
    public static final vz h = new vz(2);
    public ArrayList c;
    public long d;
    public long e;
    public ArrayList f;

    public static vc1 c(RecyclerView recyclerView, int i, long j) {
        int h2 = recyclerView.h.h();
        for (int i2 = 0; i2 < h2; i2++) {
            vc1 N = RecyclerView.N(recyclerView.h.g(i2));
            if (N.c == i && !N.j()) {
                return null;
            }
        }
        lc1 lc1Var = recyclerView.e;
        try {
            recyclerView.U();
            vc1 k = lc1Var.k(i, j);
            if (k != null) {
                if (!k.i() || k.j()) {
                    lc1Var.a(k, false);
                } else {
                    lc1Var.h(k.f642a);
                }
            }
            recyclerView.V(false);
            return k;
        } catch (Throwable th) {
            recyclerView.V(false);
            throw th;
        }
    }

    public final void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow()) {
            if (RecyclerView.D0 && !this.c.contains(recyclerView)) {
                throw new IllegalStateException("attempting to post unregistered view!");
            }
            if (this.d == 0) {
                this.d = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        xs0 xs0Var = recyclerView.i0;
        xs0Var.f725a = i;
        xs0Var.b = i2;
    }

    public final void b(long j) {
        ys0 ys0Var;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        ys0 ys0Var2;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList.get(i2);
            if (recyclerView3.getWindowVisibility() == 0) {
                xs0 xs0Var = recyclerView3.i0;
                xs0Var.b(recyclerView3, false);
                i += xs0Var.d;
            }
        }
        ArrayList arrayList2 = this.f;
        arrayList2.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                xs0 xs0Var2 = recyclerView4.i0;
                int abs = Math.abs(xs0Var2.b) + Math.abs(xs0Var2.f725a);
                for (int i5 = 0; i5 < xs0Var2.d * 2; i5 += 2) {
                    if (i3 >= arrayList2.size()) {
                        ys0Var2 = new ys0();
                        arrayList2.add(ys0Var2);
                    } else {
                        ys0Var2 = (ys0) arrayList2.get(i3);
                    }
                    int[] iArr = xs0Var2.c;
                    int i6 = iArr[i5 + 1];
                    ys0Var2.f749a = i6 <= abs;
                    ys0Var2.b = abs;
                    ys0Var2.c = i6;
                    ys0Var2.d = recyclerView4;
                    ys0Var2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList2, h);
        for (int i7 = 0; i7 < arrayList2.size() && (recyclerView = (ys0Var = (ys0) arrayList2.get(i7)).d) != null; i7++) {
            vc1 c = c(recyclerView, ys0Var.e, ys0Var.f749a ? Long.MAX_VALUE : j);
            if (c != null && c.b != null && c.i() && !c.j() && (recyclerView2 = (RecyclerView) c.b.get()) != null) {
                if (recyclerView2.F && recyclerView2.h.h() != 0) {
                    bc1 bc1Var = recyclerView2.O;
                    if (bc1Var != null) {
                        bc1Var.e();
                    }
                    androidx.recyclerview.widget.a aVar = recyclerView2.p;
                    lc1 lc1Var = recyclerView2.e;
                    if (aVar != null) {
                        aVar.t0(lc1Var);
                        recyclerView2.p.u0(lc1Var);
                    }
                    lc1Var.f343a.clear();
                    lc1Var.f();
                }
                xs0 xs0Var3 = recyclerView2.i0;
                xs0Var3.b(recyclerView2, true);
                if (xs0Var3.d != 0) {
                    try {
                        int i8 = mq1.f386a;
                        lq1.a("RV Nested Prefetch");
                        rc1 rc1Var = recyclerView2.j0;
                        wb1 wb1Var = recyclerView2.o;
                        rc1Var.d = 1;
                        rc1Var.e = wb1Var.c();
                        rc1Var.g = false;
                        rc1Var.h = false;
                        rc1Var.i = false;
                        for (int i9 = 0; i9 < xs0Var3.d * 2; i9 += 2) {
                            c(recyclerView2, xs0Var3.c[i9], j);
                        }
                        lq1.b();
                        ys0Var.f749a = false;
                        ys0Var.b = 0;
                        ys0Var.c = 0;
                        ys0Var.d = null;
                        ys0Var.e = 0;
                    } catch (Throwable th) {
                        int i10 = mq1.f386a;
                        lq1.b();
                        throw th;
                    }
                }
            }
            ys0Var.f749a = false;
            ys0Var.b = 0;
            ys0Var.c = 0;
            ys0Var.d = null;
            ys0Var.e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i = mq1.f386a;
            lq1.a("RV Prefetch");
            ArrayList arrayList = this.c;
            if (arrayList.isEmpty()) {
                this.d = 0L;
                lq1.b();
                return;
            }
            int size = arrayList.size();
            long j = 0;
            for (int i2 = 0; i2 < size; i2++) {
                RecyclerView recyclerView = (RecyclerView) arrayList.get(i2);
                if (recyclerView.getWindowVisibility() == 0) {
                    j = Math.max(recyclerView.getDrawingTime(), j);
                }
            }
            if (j == 0) {
                this.d = 0L;
                lq1.b();
            } else {
                b(TimeUnit.MILLISECONDS.toNanos(j) + this.e);
                this.d = 0L;
                lq1.b();
            }
        } catch (Throwable th) {
            this.d = 0L;
            int i3 = mq1.f386a;
            lq1.b();
            throw th;
        }
    }
}
