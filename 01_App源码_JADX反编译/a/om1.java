package a;

/* loaded from: classes.dex */
public abstract class om1 extends lz implements js0 {
    public final int f;

    public om1(int i, kz kzVar) {
        super(kzVar);
        this.f = i;
    }

    @Override // a.js0
    public final int d() {
        return this.f;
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
