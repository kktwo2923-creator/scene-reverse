package a;

/* loaded from: classes.dex */
public final class rr1 extends g00 {
    public static final /* synthetic */ int e = 0;

    static {
        new rr1();
    }

    @Override // a.g00
    public final void h(c00 c00Var, Runnable runnable) {
        wk1.h(c00Var.g(ey1.d));
        throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
    }

    @Override // a.g00
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
