package a;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class ym1 implements xx0, Serializable {
    public lr0 c;
    public volatile Object d = mz.i;
    public final Object e = this;

    public ym1(lr0 lr0Var) {
        this.c = lr0Var;
    }

    public final Object a() {
        Object obj;
        Object obj2 = this.d;
        mz mzVar = mz.i;
        if (obj2 != mzVar) {
            return obj2;
        }
        synchronized (this.e) {
            obj = this.d;
            if (obj == mzVar) {
                lr0 lr0Var = this.c;
                xk1.x(lr0Var);
                obj = lr0Var.b();
                this.d = obj;
                this.c = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.d != mz.i ? String.valueOf(a()) : "Lazy value not initialized yet.";
    }
}
