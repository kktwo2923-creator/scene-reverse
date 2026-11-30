package a;

/* loaded from: classes.dex */
public final class va1 extends wa1 implements dx0 {
    public va1(Class cls, String str, String str2) {
        super(xt.c, cls, str, str2, 0);
    }

    @Override // a.yt
    public final yw0 a() {
        fd1.f150a.getClass();
        return this;
    }

    public final void f() {
        if (this.i) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties");
        }
        yw0 e = e();
        if (e == this) {
            throw new g51("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        ((va1) ((dx0) ((ex0) e))).f();
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        f();
        throw null;
    }
}
