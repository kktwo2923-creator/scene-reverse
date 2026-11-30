package a;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class se1 implements Serializable {
    public final Throwable c;

    public se1(Throwable th) {
        xk1.A(th, "exception");
        this.c = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof se1) {
            if (xk1.g(this.c, ((se1) obj).c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.c + ')';
    }
}
