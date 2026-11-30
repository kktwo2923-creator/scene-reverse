package a;

/* loaded from: classes.dex */
public final class jf1 extends xk1 {
    @Override // a.xk1
    public final void g0(float f, float f2, hk1 hk1Var) {
        hk1Var.d(f2 * f, 180.0f, 90.0f);
        float f3 = f2 * 2.0f * f;
        dk1 dk1Var = new dk1(0.0f, 0.0f, f3, f3);
        dk1Var.f = 180.0f;
        dk1Var.g = 90.0f;
        hk1Var.g.add(dk1Var);
        bk1 bk1Var = new bk1(dk1Var);
        hk1Var.a(180.0f);
        hk1Var.h.add(bk1Var);
        hk1Var.e = 270.0f;
        float f4 = (0.0f + f3) * 0.5f;
        float f5 = (f3 - 0.0f) / 2.0f;
        double d = 270.0f;
        hk1Var.c = (((float) Math.cos(Math.toRadians(d))) * f5) + f4;
        hk1Var.d = (f5 * ((float) Math.sin(Math.toRadians(d)))) + f4;
    }
}
