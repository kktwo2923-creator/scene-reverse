package a;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class gr1 implements Serializable {
    public final Object c;
    public final Object d;
    public final Object e;

    public gr1(Number number, Float f, Number number2) {
        this.c = number;
        this.d = f;
        this.e = number2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gr1)) {
            return false;
        }
        gr1 gr1Var = (gr1) obj;
        return xk1.g(this.c, gr1Var.c) && xk1.g(this.d, gr1Var.d) && xk1.g(this.e, gr1Var.e);
    }

    public final int hashCode() {
        Object obj = this.c;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.d;
        int hashCode2 = (hashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.e;
        return hashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.c + ", " + this.d + ", " + this.e + ')';
    }
}
