package a;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class cl1 extends ic1 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f80a = false;
    public final /* synthetic */ v61 b;

    public cl1(v61 v61Var) {
        this.b = v61Var;
    }

    @Override // a.ic1
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0 && this.f80a) {
            this.f80a = false;
            this.b.f();
        }
    }

    @Override // a.ic1
    public final void b(RecyclerView recyclerView, int i, int i2) {
        if (i == 0 && i2 == 0) {
            return;
        }
        this.f80a = true;
    }
}
