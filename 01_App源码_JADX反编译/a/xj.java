package a;

/* loaded from: classes.dex */
public final class xj {

    /* renamed from: a, reason: collision with root package name */
    public int f714a;
    public int b;
    public Object c;
    public int d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xj)) {
            return false;
        }
        xj xjVar = (xj) obj;
        int i = this.f714a;
        if (i != xjVar.f714a) {
            return false;
        }
        if (i == 8 && Math.abs(this.d - this.b) == 1 && this.d == xjVar.b && this.b == xjVar.d) {
            return true;
        }
        if (this.d != xjVar.d || this.b != xjVar.b) {
            return false;
        }
        Object obj2 = this.c;
        if (obj2 != null) {
            if (!obj2.equals(xjVar.c)) {
                return false;
            }
        } else if (xjVar.c != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((this.f714a * 31) + this.b) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[");
        int i = this.f714a;
        sb.append(i != 1 ? i != 2 ? i != 4 ? i != 8 ? "??" : "mv" : "up" : "rm" : "add");
        sb.append(",s:");
        sb.append(this.b);
        sb.append("c:");
        sb.append(this.d);
        sb.append(",p:");
        sb.append(this.c);
        sb.append("]");
        return sb.toString();
    }
}
