package a;

/* loaded from: classes.dex */
public class ew0 extends l81 {
    @Override // a.l81
    public final void a(Throwable th, Throwable th2) {
        xk1.A(th, "cause");
        xk1.A(th2, "exception");
        Integer num = dw0.f120a;
        if (num == null || num.intValue() >= 19) {
            th.addSuppressed(th2);
        } else {
            super.a(th, th2);
        }
    }
}
