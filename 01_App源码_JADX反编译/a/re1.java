package a;

/* loaded from: classes.dex */
public abstract class re1 extends qe1 implements js0 {
    public final int d;

    public re1(kz kzVar) {
        super(kzVar);
        this.d = 2;
    }

    @Override // a.js0
    public final int d() {
        return this.d;
    }

    @Override // a.nr
    public final String toString() {
        if (this.c != null) {
            return super.toString();
        }
        fd1.f150a.getClass();
        String a2 = gd1.a(this);
        xk1.z(a2, "renderLambdaToString(this)");
        return a2;
    }
}
