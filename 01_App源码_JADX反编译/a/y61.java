package a;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class y61 implements Serializable {
    public final Object c;
    public final Object d;

    public y61(Object obj, Object obj2) {
        this.c = obj;
        this.d = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y61)) {
            return false;
        }
        y61 y61Var = (y61) obj;
        return xk1.g(this.c, y61Var.c) && xk1.g(this.d, y61Var.d);
    }

    public final int hashCode() {
        Object obj = this.c;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.d;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.c + ", " + this.d + ')';
    }
}
