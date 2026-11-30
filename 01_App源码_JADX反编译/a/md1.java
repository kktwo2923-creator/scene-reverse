package a;

/* loaded from: classes.dex */
public final class md1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f373a;
    public final int b;
    public final int c;
    public final float d;

    public md1(float f, int i, int i2, int i3) {
        this.f373a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof md1)) {
            return false;
        }
        md1 md1Var = (md1) obj;
        return this.f373a == md1Var.f373a && this.b == md1Var.b && this.c == md1Var.c && Float.compare(this.d, md1Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + ((Integer.hashCode(this.c) + ((Integer.hashCode(this.b) + (Integer.hashCode(this.f373a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Mode(modeId=" + this.f373a + ", width=" + this.b + ", height=" + this.c + ", refreshRate=" + this.d + ")";
    }
}
