package a;

/* loaded from: classes.dex */
public final class c01 extends hu1 {
    public static final fc0 e = new fc0(1);
    public final il1 d = new il1();

    @Override // a.hu1
    public final void b() {
        il1 il1Var = this.d;
        int i = il1Var.e;
        if (i > 0) {
            dl1.t(il1Var.d[0]);
            throw null;
        }
        Object[] objArr = il1Var.d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        il1Var.e = 0;
    }
}
