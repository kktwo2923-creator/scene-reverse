package a;

/* loaded from: classes.dex */
public final class kp1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f324a;
    public final int b;
    public final int c;
    public final int d;

    public kp1(int i, int i2, int i3, int i4) {
        this.f324a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kp1)) {
            return false;
        }
        kp1 kp1Var = (kp1) obj;
        return this.f324a == kp1Var.f324a && this.b == kp1Var.b && this.c == kp1Var.c && this.d == kp1Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + ((Integer.hashCode(this.c) + ((Integer.hashCode(this.b) + (Integer.hashCode(this.f324a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TimeLines(max=" + this.f324a + ", columns=" + this.b + ", lineInterval=" + this.c + ", textInterval=" + this.d + ")";
    }
}
