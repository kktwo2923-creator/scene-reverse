package a;

/* loaded from: classes.dex */
public final class qv0 extends ov0 {
    public static final qv0 f = new qv0(1, 0, 1);

    @Override // a.ov0
    public final boolean equals(Object obj) {
        if (obj instanceof qv0) {
            if (!isEmpty() || !((qv0) obj).isEmpty()) {
                qv0 qv0Var = (qv0) obj;
                if (this.c == qv0Var.c) {
                    if (this.d == qv0Var.d) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // a.ov0
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.c * 31) + this.d;
    }

    @Override // a.ov0
    public final boolean isEmpty() {
        return this.c > this.d;
    }

    @Override // a.ov0
    public final String toString() {
        return this.c + ".." + this.d;
    }
}
