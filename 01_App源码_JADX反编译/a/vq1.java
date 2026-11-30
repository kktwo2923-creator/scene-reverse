package a;

/* loaded from: classes.dex */
public final class vq1 extends sq1 {

    /* renamed from: a, reason: collision with root package name */
    public wq1 f658a;

    @Override // a.sq1, a.qq1
    public final void b() {
        wq1 wq1Var = this.f658a;
        if (wq1Var.C) {
            return;
        }
        wq1Var.F();
        wq1Var.C = true;
    }

    @Override // a.qq1
    public final void d(rq1 rq1Var) {
        wq1 wq1Var = this.f658a;
        int i = wq1Var.B - 1;
        wq1Var.B = i;
        if (i == 0) {
            wq1Var.C = false;
            wq1Var.m();
        }
        rq1Var.v(this);
    }
}
