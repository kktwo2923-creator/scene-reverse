package a;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class of0 extends ic1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rf0 f436a;

    public of0(rf0 rf0Var) {
        this.f436a = rf0Var;
    }

    @Override // a.ic1
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int computeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        rf0 rf0Var = this.f436a;
        int computeVerticalScrollRange = rf0Var.s.computeVerticalScrollRange();
        int i3 = rf0Var.r;
        int i4 = computeVerticalScrollRange - i3;
        int i5 = rf0Var.f508a;
        rf0Var.t = i4 > 0 && i3 >= i5;
        int computeHorizontalScrollRange = rf0Var.s.computeHorizontalScrollRange();
        int i6 = rf0Var.q;
        boolean z = computeHorizontalScrollRange - i6 > 0 && i6 >= i5;
        rf0Var.u = z;
        boolean z2 = rf0Var.t;
        if (!z2 && !z) {
            if (rf0Var.v != 0) {
                rf0Var.j(0);
                return;
            }
            return;
        }
        if (z2) {
            float f = i3;
            rf0Var.l = (int) ((((f / 2.0f) + computeVerticalScrollOffset) * f) / computeVerticalScrollRange);
            rf0Var.k = Math.min(i3, (i3 * i3) / computeVerticalScrollRange);
        }
        if (rf0Var.u) {
            float f2 = computeHorizontalScrollOffset;
            float f3 = i6;
            rf0Var.o = (int) ((((f3 / 2.0f) + f2) * f3) / computeHorizontalScrollRange);
            rf0Var.n = Math.min(i6, (i6 * i6) / computeHorizontalScrollRange);
        }
        int i7 = rf0Var.v;
        if (i7 == 0 || i7 == 1) {
            rf0Var.j(1);
        }
    }
}
