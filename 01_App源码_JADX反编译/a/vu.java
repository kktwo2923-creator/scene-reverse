package a;

import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class vu extends sq1 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f662a = false;
    public final /* synthetic */ ViewGroup b;

    public vu(ViewGroup viewGroup) {
        this.b = viewGroup;
    }

    @Override // a.sq1, a.qq1
    public final void a() {
        bu1.a(this.b, false);
        this.f662a = true;
    }

    @Override // a.sq1, a.qq1
    public final void c() {
        bu1.a(this.b, false);
    }

    @Override // a.qq1
    public final void d(rq1 rq1Var) {
        if (!this.f662a) {
            bu1.a(this.b, false);
        }
        rq1Var.v(this);
    }

    @Override // a.sq1, a.qq1
    public final void e() {
        bu1.a(this.b, true);
    }
}
