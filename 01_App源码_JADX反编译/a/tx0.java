package a;

import java.io.Serializable;

/* loaded from: classes.dex */
public abstract class tx0 implements js0, Serializable {
    public final int c;

    public tx0(int i) {
        this.c = i;
    }

    @Override // a.js0
    public final int d() {
        return this.c;
    }

    public final String toString() {
        fd1.f150a.getClass();
        String a2 = gd1.a(this);
        xk1.z(a2, "renderLambdaToString(this)");
        return a2;
    }
}
