package a;

/* loaded from: classes.dex */
public final class r81 extends q81 {
    public final Object d;

    public r81(int i) {
        super(i, 1);
        this.d = new Object();
    }

    @Override // a.q81
    public final Object a() {
        Object a2;
        synchronized (this.d) {
            a2 = super.a();
        }
        return a2;
    }

    @Override // a.q81
    public final boolean b(Object obj) {
        boolean b;
        synchronized (this.d) {
            b = super.b(obj);
        }
        return b;
    }
}
