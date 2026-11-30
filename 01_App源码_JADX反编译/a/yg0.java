package a;

/* loaded from: classes.dex */
public final class yg0 implements Comparable {
    public int c;
    public int d;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        yg0 yg0Var = (yg0) obj;
        int i = this.d;
        int i2 = yg0Var.d;
        return i != i2 ? i - i2 : this.c - yg0Var.c;
    }

    public final String toString() {
        return "Order{order=" + this.d + ", index=" + this.c + '}';
    }
}
