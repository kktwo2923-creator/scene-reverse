package a;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class sd0 implements c00, Serializable {
    public static final sd0 c = new sd0();

    @Override // a.c00
    public final c00 c(c00 c00Var) {
        xk1.A(c00Var, "context");
        return c00Var;
    }

    @Override // a.c00
    public final c00 d(b00 b00Var) {
        xk1.A(b00Var, "key");
        return this;
    }

    @Override // a.c00
    public final a00 g(b00 b00Var) {
        xk1.A(b00Var, "key");
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // a.c00
    public final Object k(Object obj, as0 as0Var) {
        return obj;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }
}
